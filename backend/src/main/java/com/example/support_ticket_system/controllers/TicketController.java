package com.example.support_ticket_system.controllers;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.support_ticket_system.models.Ticket;
import com.example.support_ticket_system.models.User;
import com.example.support_ticket_system.repository.TicketRepository;
import com.example.support_ticket_system.repository.UserRepository;

@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    @Autowired 
    private TicketRepository ticketRepository;

    @Autowired
    private UserRepository userRepository;

    // ===========================================================
    // 1️⃣ CREATE TICKET — AUTO ASSIGN TO LEAST BUSY ADMIN
    // ===========================================================
    @PostMapping("")
    public ResponseEntity<?> createTicket(@RequestBody Ticket ticket, Authentication auth) {

        if (auth == null || !(auth.getPrincipal() instanceof User)) {
            return ResponseEntity.status(403).body("Unauthorized");
        }

        User user = (User) auth.getPrincipal();

        // Get list of admins
        List<User> admins = userRepository.findByRole("Admin");
        if (admins.isEmpty()) {
            return ResponseEntity.badRequest().body("No admins available to assign ticket!");
        }

        // Pick admin with least active tickets
        User selectedAdmin = admins.stream()
                .min((a, b) -> a.getActiveTicketCount() - b.getActiveTicketCount())
                .orElse(admins.get(0));

        // Save ticket
        ticket.setUser(user);
        ticket.setAssignedTo(selectedAdmin.getEmail());
        ticket.setStatus("OPEN");
        ticket.setCreatedAt(LocalDateTime.now());
        ticket.setLastUpdatedAt(LocalDateTime.now());
        ticket.setLastUpdatedBy("System");
        ticket.setUpdateMessage("Ticket created");

        ticketRepository.save(ticket);

        // Increase admin workload
        selectedAdmin.setActiveTicketCount(selectedAdmin.getActiveTicketCount() + 1);
        userRepository.save(selectedAdmin);

        return ResponseEntity.ok("Ticket assigned to admin: " + selectedAdmin.getName());
    }

    // ===========================================================
    // 2️⃣ USER — VIEW OWN TICKETS
    // ===========================================================
    @GetMapping("/my")
    public ResponseEntity<?> getMyTickets(Authentication auth) {

        if (auth == null || !(auth.getPrincipal() instanceof User)) {
            return ResponseEntity.status(403).body("Unauthorized");
        }

        User user = (User) auth.getPrincipal();
        return ResponseEntity.ok(ticketRepository.findByUser(user));
    }

    // ===========================================================
    // 3️⃣ ADMIN — VIEW TICKETS ASSIGNED TO ME
    // ===========================================================
    @GetMapping("/assigned")
    public ResponseEntity<?> getAssignedTickets(Authentication auth) {

        if (auth == null || !(auth.getPrincipal() instanceof User)) {
            return ResponseEntity.status(403).body("Unauthorized");
        }

        User admin = (User) auth.getPrincipal();

        if (!admin.getRole().equals("Admin")) {
            return ResponseEntity.status(403).body("Only admins can view assigned tickets");
        }

        return ResponseEntity.ok(ticketRepository.findByAssignedTo(admin.getEmail()));
    }

    // ===========================================================
    // 4️⃣ ADMIN — UPDATE A TICKET (status / update message)
    // ===========================================================
    @PutMapping("/{id}/update")
    public ResponseEntity<?> updateTicket(@PathVariable Long id,
                                          @RequestBody Ticket updateData,
                                          Authentication auth) {

        if (auth == null || !(auth.getPrincipal() instanceof User)) {
            return ResponseEntity.status(403).body("Unauthorized");
        }

        User admin = (User) auth.getPrincipal();

        if (!admin.getRole().equals("Admin")) {
            return ResponseEntity.status(403).body("Only admins can update tickets");
        }

        Ticket ticket = ticketRepository.findById(id).orElse(null);
        if (ticket == null) {
            return ResponseEntity.badRequest().body("Ticket not found");
        }

        // Admin updates status & message only
        ticket.setStatus(updateData.getStatus());
        ticket.setUpdateMessage(updateData.getUpdateMessage());
        ticket.setLastUpdatedAt(LocalDateTime.now());
        ticket.setLastUpdatedBy(admin.getEmail());

        ticketRepository.save(ticket);

        return ResponseEntity.ok("Ticket updated successfully");
    }
    // ===========================================================
// 5️⃣ USER OR ADMIN — GET TICKET BY ID
// ===========================================================
@GetMapping("/{id}")
public ResponseEntity<?> getTicketById(@PathVariable("id") Long id, Authentication auth) {

    if (auth == null || !(auth.getPrincipal() instanceof User)) {
        return ResponseEntity.status(403).body("Unauthorized");
    }

    Ticket ticket = ticketRepository.findById(id).orElse(null);

    if (ticket == null) {
        return ResponseEntity.badRequest().body("Ticket not found");
    }

    return ResponseEntity.ok(ticket);
}

    
}


