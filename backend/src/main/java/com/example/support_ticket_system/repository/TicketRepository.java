package com.example.support_ticket_system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.support_ticket_system.models.Ticket;
import com.example.support_ticket_system.models.User;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByUser(User user);
    List<Ticket> findByAssignedTo(String assignedToEmail);
    List<Ticket> findByStatus(String status);
}
