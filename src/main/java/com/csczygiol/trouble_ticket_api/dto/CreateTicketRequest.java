package com.csczygiol.trouble_ticket_api.dto;

import com.csczygiol.trouble_ticket_api.model.TicketPriority;
import jakarta.validation.constraints.*;

public record CreateTicketRequest(
    @NotBlank @Size(min = 3, max = 255) String title,
    @NotBlank String description,
    @NotNull TicketPriority priority,
    @NotBlank String reportedBy,
    String assignedTo
) {}