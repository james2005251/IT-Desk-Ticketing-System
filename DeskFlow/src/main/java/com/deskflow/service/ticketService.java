package com.deskflow.service;


import java.util.ArrayList;
import java.util.List;

import com.deskflow.model.ticket;
import com.deskflow.model.ticketPriority;

public class ticketService {

    // Stores all tickets
    private final List<ticket> tickets = new ArrayList<>();

    // Keeps track of the next ticket ID
    private int nextTicketId = 1;

    // Creates a new ticket
    public ticket createTicket(
            String employeeName,
            String employeeEmail,
            String subject,
            String description,
            ticketPriority priority) {

        ticket ticket = new ticket(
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
    public List<ticket> getAllTickets() {
        return List.copyOf(tickets);
    }

    // Finds a ticket using its ID
    public ticket getTicketById(int id) {

        for (ticket ticket : tickets) {

            if (ticket.getId() == id) {
                return ticket;
            }
        }

        return null;
    }
}