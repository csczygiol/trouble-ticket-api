package com.csczygiol.trouble_ticket_api;

import com.csczygiol.trouble_ticket_api.model.TicketPriority;
import com.csczygiol.trouble_ticket_api.model.TicketStatus;
import com.csczygiol.trouble_ticket_api.repository.TroubleTicketRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class TroubleTicketControllerTest {

    @Autowired MockMvc mockMvc;
    @Autowired TroubleTicketRepository repository;

    @BeforeEach
    void setUp() {
        repository.deleteAll();
    }

    @Test
    void createTicket_returnsCreatedWithNewStatus() throws Exception {
        mockMvc.perform(post("/api/v1/tickets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "title": "Test ticket",
                          "description": "Something is broken",
                          "priority": "HIGH",
                          "reportedBy": "jan.kowalski"
                        }
                        """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.status").value("NEW"))
                .andExpect(jsonPath("$.priority").value("HIGH"))
                .andExpect(jsonPath("$.reportedBy").value("jan.kowalski"));
    }

    @Test
    void createTicket_validationFails_whenTitleTooShort() throws Exception {
        mockMvc.perform(post("/api/v1/tickets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "title": "AB",
                          "description": "Something is broken",
                          "priority": "HIGH",
                          "reportedBy": "jan.kowalski"
                        }
                        """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getTicket_returnsTicket() throws Exception {
        String response = mockMvc.perform(post("/api/v1/tickets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "title": "Get me by ID",
                          "description": "Description here",
                          "priority": "LOW",
                          "reportedBy": "user1"
                        }
                        """))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        String id = com.jayway.jsonpath.JsonPath.read(response, "$.id");

        mockMvc.perform(get("/api/v1/tickets/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(id))
                .andExpect(jsonPath("$.title").value("Get me by ID"));
    }

    @Test
    void getTicket_returns404_whenNotFound() throws Exception {
        mockMvc.perform(get("/api/v1/tickets/00000000-0000-0000-0000-000000000000"))
                .andExpect(status().isNotFound());
    }

    @Test
    void updateStatus_changesStatus() throws Exception {
        String response = mockMvc.perform(post("/api/v1/tickets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "title": "Status test ticket",
                          "description": "Will change status",
                          "priority": "MEDIUM",
                          "reportedBy": "user2"
                        }
                        """))
                .andReturn().getResponse().getContentAsString();

        String id = com.jayway.jsonpath.JsonPath.read(response, "$.id");

        mockMvc.perform(patch("/api/v1/tickets/" + id + "/status")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        { "status": "IN_PROGRESS" }
                        """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("IN_PROGRESS"));
    }

    @Test
    void deleteTicket_returns204_thenNotFound() throws Exception {
        String response = mockMvc.perform(post("/api/v1/tickets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "title": "To be deleted",
                          "description": "Will be gone soon",
                          "priority": "LOW",
                          "reportedBy": "user3"
                        }
                        """))
                .andReturn().getResponse().getContentAsString();

        String id = com.jayway.jsonpath.JsonPath.read(response, "$.id");

        mockMvc.perform(delete("/api/v1/tickets/" + id))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/v1/tickets/" + id))
                .andExpect(status().isNotFound());
    }

    @Test
    void listTickets_filtersByStatus() throws Exception {
        mockMvc.perform(post("/api/v1/tickets")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {
                          "title": "Filtered ticket",
                          "description": "Should appear in filter",
                          "priority": "CRITICAL",
                          "reportedBy": "user4"
                        }
                        """))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/api/v1/tickets?status=NEW"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content", hasSize(greaterThanOrEqualTo(1))))
                .andExpect(jsonPath("$.content[0].status").value("NEW"));
    }
}