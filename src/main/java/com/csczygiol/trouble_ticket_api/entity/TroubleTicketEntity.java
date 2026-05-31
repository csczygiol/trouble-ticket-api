package com.csczygiol.trouble_ticket_api.entity;

import com.csczygiol.trouble_ticket_api.model.TicketStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "trouble_ticket")
public class TroubleTicketEntity {

    @Id
    private String id;

    private String externalId;

    private Long serviceId;

    private String description;

    @Enumerated(EnumType.STRING)
    private TicketStatus status;
}