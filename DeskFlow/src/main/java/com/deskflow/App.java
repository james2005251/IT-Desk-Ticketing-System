package com.deskflow;


import com.deskflow.model.ticket;
import com.deskflow.model.ticketPriority;
import com.deskflow.service.ticketService;

public class App {

    public static void main(String[] args) {

        ticketService ticketService = new ticketService();

        // Create first ticket
        ticketService.createTicket(
                "John Smith",
                "john@email.com",
                "Laptop won't connect to Wi-Fi",
                "Employee cannot connect to the office network.",
                ticketPriority.HIGH
        );

        // Create second ticket
        ticketService.createTicket(
                "Sarah Johnson",
                "sarah@email.com",
                "Printer not working",
                "Printer is showing an error message.",
                ticketPriority.MEDIUM
        );

        // Display all tickets
        for (ticket ticket : ticketService.getAllTickets()) {

            System.out.println("----------------------------");
            System.out.println("Ticket ID: " + ticket.getId());
            System.out.println("Employee: " + ticket.getEmployeeName());
            System.out.println("Subject: " + ticket.getSubject());
            System.out.println("Priority: " + ticket.getPriority());
            System.out.println("Status: " + ticket.getStatus());
        }
    }
}