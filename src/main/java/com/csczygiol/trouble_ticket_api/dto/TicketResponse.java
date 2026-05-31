package com.csczygiol.trouble_ticket_api.dto;

import com.csczygiol.trouble_ticket_api.entity.TroubleTicketEntity;
import com.csczygiol.trouble_ticket_api.model.TicketPriority;
import com.csczygiol.trouble_ticket_api.model.TicketStatus;

import java.time.Instant;
import java.util.UUID;

public record TicketResponse(
    UUID id,
    String title,
    String description,
    TicketStatus status,
    TicketPriority priority,
    String reportedBy,
    String assignedTo,
    Instant createdAt,
    Instant updatedAt
) {
    public static TicketResponse from(TroubleTicketEntity e) {
        return new TicketResponse(
            e.getId(), e.getTitle(), e.getDescription(),
            e.getStatus(), e.getPriority(),
            e.getReportedBy(), e.getAssignedTo(),
            e.getCreatedAt(), e.getUpdatedAt()
        );
    }
}