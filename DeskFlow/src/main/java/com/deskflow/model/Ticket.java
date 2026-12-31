package com.deskflow.model;

import java.time.LocalDateTime;

public class ticket {

    private int id;
    private String employeeName;
    private String employeeEmail;
    private String subject;
    private String description;

    private transient ticketPriority priority;
    private ticketStatus status;

    private String assignedTechnician;
    private LocalDateTime dateCreated;

    // Constructor
    public ticket(int id, String employeeName,
                  String employeeEmail, String subject,
                  String description, ticketPriority priority) {

        this.id = id;
        this.employeeName = employeeName;
        this.employeeEmail = employeeEmail;
        this.subject = subject;
        this.description = description;
        this.priority = priority;

        this.status = ticketStatus.OPEN;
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

    public ticketPriority getPriority() {
        return priority;
    }

    public ticketStatus getStatus() {
        return status;
    }

    public String getAssignedTechnician() {
        return assignedTechnician;
    }

    public LocalDateTime getDateCreated() {
        return dateCreated;
    }

    // Setters
    public void setStatus(ticketStatus status) {
        this.status = status;
    }

    public void setPriority(ticketPriority priority) {
        this.priority = priority;
    }

    public void setAssignedTechnician(String technician) {
        this.assignedTechnician = technician;
    }
}