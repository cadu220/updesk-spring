package com.hesk.updesk.controller;

import com.hesk.updesk.dtos.TicketRequestDTO;
import com.hesk.updesk.dtos.TicketResponseDTO;
import com.hesk.updesk.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ticket")
public class TicketController {

    @Autowired
    private TicketService ticketService;

    @PostMapping
    public ResponseEntity<TicketResponseDTO> registerTicket(@RequestBody @Valid TicketRequestDTO ticketDto){
        TicketResponseDTO retorno  = ticketService.registerTicket(ticketDto);
        return ResponseEntity.ok(retorno);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TicketResponseDTO> updateTicket(@PathVariable Long id,@RequestBody @Valid TicketRequestDTO ticketDto){
        TicketResponseDTO retorno  = ticketService.updateTIcket(id, ticketDto);
        return ResponseEntity.ok(retorno);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> updateTicket(@PathVariable Long id){
        ticketService.deleteTicket(id);
        return ResponseEntity.ok("Ticket deletado com sucesso!");
    }


}
