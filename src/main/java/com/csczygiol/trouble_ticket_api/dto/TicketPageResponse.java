package com.csczygiol.trouble_ticket_api.dto;

import org.springframework.data.domain.Page;

import java.util.List;

public record TicketPageResponse(
    List<TicketResponse> content,
    int page,
    int size,
    long totalElements,
    int totalPages
) {
    public static TicketPageResponse from(Page<TicketResponse> p) {
        return new TicketPageResponse(
            p.getContent(),
            p.getNumber(),
            p.getSize(),
            p.getTotalElements(),
            p.getTotalPages()
        );
    }
}