package com.company.troubleticket.dto;

import com.company.troubleticket.model.TicketPriority;
import com.company.troubleticket.model.TicketStatus;
import com.company.troubleticket.model.TroubleTicketEntity;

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