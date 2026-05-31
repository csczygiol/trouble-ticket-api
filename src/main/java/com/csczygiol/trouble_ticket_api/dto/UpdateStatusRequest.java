package com.company.troubleticket.dto;

import com.company.troubleticket.model.TicketStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateStatusRequest(
    @NotNull TicketStatus status
) {}