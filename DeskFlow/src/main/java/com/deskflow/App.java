package com.deskflow;


import com.deskflow.model.Ticket;
import com.deskflow.model.TicketPriority;
import com.deskflow.model.TicketStatus;
import com.deskflow.service.TicketService;

public class App {

    public static void main(String[] args) {

        TicketService ticketService = new TicketService();

        // Create first ticket
        ticketService.createTicket(
                "John Smith",
                "john@email.com",
                "Laptop won't connect to Wi-Fi",
                "Employee cannot connect to the office network.",
                TicketPriority.HIGH
        );

        // Create second ticket
        ticketService.createTicket(
                "Sarah Johnson",
                "sarah@email.com",
                "Printer not working",
                "Printer is showing an error message.",
                TicketPriority.MEDIUM
        );

        // Display all tickets
        for (Ticket ticket : ticketService.getAllTickets()) {

            System.out.println("----------------------------");
            System.out.println("Ticket ID: " + ticket.getId());
            System.out.println("Employee: " + ticket.getEmployeeName());
            System.out.println("Subject: " + ticket.getSubject());
            System.out.println("Priority: " + ticket.getPriority());
            System.out.println("Status: " + ticket.getStatus());
        }

        ticketService.updateTicketStatus(1, TicketStatus.IN_PROGRESS);
        ticketService.assignTechnician(1, "James");
        

        System.out.println("Technician: " + Ticket.getAssignedTechnician());
        System.out.println("Created: " + Ticket.getDateCreated());
    }
}