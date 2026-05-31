package com.csczygiol.trouble_ticket_api.repository;

import com.csczygiol.trouble_ticket_api.entity.TroubleTicketEntity;
import com.csczygiol.trouble_ticket_api.model.TicketPriority;
import com.csczygiol.trouble_ticket_api.model.TicketStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TroubleTicketRepository extends JpaRepository<TroubleTicketEntity, UUID> {

    Page<TroubleTicketEntity> findByStatusAndPriority(TicketStatus status, TicketPriority priority, Pageable pageable);
    Page<TroubleTicketEntity> findByStatus(TicketStatus status, Pageable pageable);
    Page<TroubleTicketEntity> findByPriority(TicketPriority priority, Pageable pageable);
}