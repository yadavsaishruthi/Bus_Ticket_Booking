package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TicketService {

    @Autowired
    private TicketRepository repository;

    public Ticket saveTicket(Ticket ticket) {
        return repository.save(ticket);
    }

    public List<Ticket> getAllTickets() {
        return repository.findAll();
    }

    public List<Ticket> getTicketsByEmail(String email) {
        return repository.findByEmail(email);
    }

    public Ticket getTicket(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteTicket(Integer id) {
        repository.deleteById(id);
    }
}