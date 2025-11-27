package com.hesk.updesk.repository;

import com.hesk.updesk.models.Ticket;
import com.hesk.updesk.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {

//    Ticket findByLogin(String login);
    
}
