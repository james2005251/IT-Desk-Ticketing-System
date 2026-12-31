package com.deskflow.model;

import java.time.LocalDateTime;

public class Ticket {

    private int id;
    private String employeeName;
    private String employeeEmail;
    private String subject;
    private String description;

    private transient TicketPriority priority;
    private TicketStatus status;

    private String assignedTechnician;
    private LocalDateTime dateCreated;

    // Constructor
    public Ticket(int id, String employeeName,
                  String employeeEmail, String subject,
                  String description, TicketPriority priority) {

        this.id = id;
        this.employeeName = employeeName;
        this.employeeEmail = employeeEmail;
        this.subject = subject;
        this.description = description;
        this.priority = priority;

        this.status = TicketStatus.OPEN;
        this.assignedTechnician = "Unassigned";
        this.dateCreated = LocalDateTime.now();
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getEmployeeEmail() {
        return employeeEmail;
    }

    public String getSubject() {
        return subject;
    }

    public String getDescription() {
        return description;
    }

    public TicketPriority getPriority() {
        return priority;
    }

    public TicketStatus getStatus() {
        return status;
    }

    public String getAssignedTechnician() {
        return assignedTechnician;
    }

    public LocalDateTime getDateCreated() {
        return dateCreated;
    }

    // Setters
    public void setStatus(TicketStatus status) {
        this.status = status;
    }

    public void setPriority(TicketPriority priority) {
        this.priority = priority;
    }

    public void setAssignedTechnician(String technician) {
        this.assignedTechnician = technician;
    }
}