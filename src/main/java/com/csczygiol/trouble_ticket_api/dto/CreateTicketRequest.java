package com.company.troubleticket.dto;

import com.company.troubleticket.model.TicketPriority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateTicketRequest(
    @NotBlank @Size(min = 3, max = 255) String title,
    @NotBlank String description,
    @NotNull TicketPriority priority,
    @NotBlank String reportedBy,
    String assignedTo
) {}