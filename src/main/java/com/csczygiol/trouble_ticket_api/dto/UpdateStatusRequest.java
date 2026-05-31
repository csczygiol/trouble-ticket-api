package com.csczygiol.trouble_ticket_api.dto;

import com.csczygiol.trouble_ticket_api.model.TicketStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateStatusRequest(
    @NotNull TicketStatus status
) {}