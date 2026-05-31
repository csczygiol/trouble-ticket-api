package com.csczygiol.trouble_ticket_api.service;

import com.csczygiol.trouble_ticket_api.dto.*;
import com.csczygiol.trouble_ticket_api.entity.TroubleTicketEntity;
import com.csczygiol.trouble_ticket_api.exception.TicketNotFoundException;
import com.csczygiol.trouble_ticket_api.model.TicketPriority;
import com.csczygiol.trouble_ticket_api.model.TicketStatus;
import com.csczygiol.trouble_ticket_api.repository.TroubleTicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TroubleTicketService {

    private final TroubleTicketRepository repository;

    public Page<TicketResponse> list(TicketStatus status, TicketPriority priority, int page, int size) {
        var pageable = PageRequest.of(page, size);
        Page<TroubleTicketEntity> result;
        if (status != null && priority != null) {
            result = repository.findByStatusAndPriority(status, priority, pageable);
        } else if (status != null) {
            result = repository.findByStatus(status, pageable);
        } else if (priority != null) {
            result = repository.findByPriority(priority, pageable);
        } else {
            result = repository.findAll(pageable);
        }
        return result.map(TicketResponse::from);
    }

    public TicketResponse get(UUID id) {
        return TicketResponse.from(findOrThrow(id));
    }

    @Transactional
    public TicketResponse create(CreateTicketRequest req) {
        var entity = new TroubleTicketEntity();
        entity.setTitle(req.title());
        entity.setDescription(req.description());
        entity.setPriority(req.priority());
        entity.setReportedBy(req.reportedBy());
        entity.setAssignedTo(req.assignedTo());
        entity.setStatus(TicketStatus.NEW);
        return TicketResponse.from(repository.save(entity));
    }

    @Transactional
    public TicketResponse update(UUID id, UpdateTicketRequest req) {
        var entity = findOrThrow(id);
        entity.setTitle(req.title());
        entity.setDescription(req.description());
        entity.setPriority(req.priority());
        entity.setAssignedTo(req.assignedTo());
        return TicketResponse.from(repository.save(entity));
    }

    @Transactional
    public TicketResponse updateStatus(UUID id, UpdateStatusRequest req) {
        var entity = findOrThrow(id);
        entity.setStatus(req.status());
        return TicketResponse.from(repository.save(entity));
    }

    @Transactional
    public void delete(UUID id) {
        findOrThrow(id);
        repository.deleteById(id);
    }

    private TroubleTicketEntity findOrThrow(UUID id) {
        return repository.findById(id)
                .orElseThrow(() -> new TicketNotFoundException(id));
    }
}