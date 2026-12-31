package com.deskflow.service;


import java.util.ArrayList;
import java.util.List;

import com.deskflow.model.Ticket;
import com.deskflow.model.TicketPriority;
import com.deskflow.model.TicketStatus;

public class TicketService {

    // Stores all tickets
    private final List<Ticket> tickets = new ArrayList<>();

    // Keeps track of the next ticket ID
    private int nextTicketId = 1;

    // Creates a new ticket
    public Ticket createTicket(
            String employeeName,
            String employeeEmail,
            String subject,
            String description,
            TicketPriority priority) {

        Ticket ticket = new Ticket(
                nextTicketId,
                employeeName,
                employeeEmail,
                subject,
                description,
                priority
        );

        tickets.add(ticket);

        nextTicketId++;

        return ticket;
    }

    // Returns all tickets
    public List<Ticket> getAllTickets() {
        return List.copyOf(tickets);
    }

    // Finds a ticket using its ID
    public Ticket getTicketById(int id) {

        for (Ticket ticket : tickets) {

            if (ticket.getId() == id) {
                return ticket;
            }
        }

        return null;
    }

    //Changes the status of a ticket
    public boolean updateTicketStatus(int id, TicketStatus newStatus){
        Ticket ticket = getTicketById(id);

        if (ticket == null){
            return false;
        }

        ticket.setStatus(newStatus);
        return true;
    }

    //Can change the assigned tech on a laptop
    public boolean assignTechnician(int id, String technician){
        Ticket ticket = getTicketById(id);

        if (ticket == null) {
            return false;
        }

        ticket.setAssignedTechnician(technician);
        return true;
    }

}