package com.deskflow.model;

import java.time.LocalDateTime;

public class Ticket {
    
    private int id;
    private String employeeName;
    private String employeeEmail;
    private String subject;
    private String description;

    private ticketPriority priority;
    private ticketStatus status;

    private String assignedTechnician;
    private LocalDateTime dateCreated;

    public Ticket(int id, String employeeName, String employeeEmail, String subject, String description, ticketPriority priority){
        this.id = id;
        this.employeeName = employeeName;
        this.employeeEmail = employeeEmail;
        this.subject = subject;
        this.description = description;
        this.priority = priority;
        
        this.status = ticketStatus.OPEN;
        this.assignedTechnician = "Unassigned";
        this.dateCreated = localDateTime.now();

    }
}
