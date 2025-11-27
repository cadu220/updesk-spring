package com.hesk.updesk.service;

import com.hesk.updesk.dtos.TicketRequestDTO;
import com.hesk.updesk.dtos.TicketResponseDTO;
import com.hesk.updesk.mapper.TicketMapper;
import com.hesk.updesk.models.Ticket;
import com.hesk.updesk.models.User;
import com.hesk.updesk.repository.ModeloRepositoryMapper;
import com.hesk.updesk.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import utils.MapperUtil;

@Service
public class TicketService {

    @Autowired
    private TicketRepository  ticketRepository;

    @Autowired
    private TicketMapper mapperUtil;

    public TicketResponseDTO registerTicket(TicketRequestDTO dto){
        Ticket ticket = mapperUtil.toEntity(dto);
        Ticket newTicket = ticketRepository.save(ticket);
        return mapperUtil.toDto(newTicket);
    }

    public TicketResponseDTO updateTIcket(Long id,TicketRequestDTO dto){
        Ticket existing = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket não encontrado"));
        Ticket ticket = mapperUtil.toEntity(dto);
        Ticket updated = ticketRepository.save(ticket);
        return mapperUtil.toDto(updated);
    }

    public void deleteTicket(Long id){
        Ticket existing = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket não encontrado"));
        ticketRepository.delete(existing);
    }

}
