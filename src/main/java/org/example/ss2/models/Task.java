package org.example.ss2.models;

public class Task {
    private Long id;
    private String title;
    private String description;
    private String priority;
    private String assignedTo;

    public Task() {
    }

    public Task(Long id, String priority, String assignedTo, String description, String title) {
        this.id = id;
        this.priority = priority;
        this.assignedTo = assignedTo;
        this.description = description;
        this.title = title;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(String assignedTo) {
        this.assignedTo = assignedTo;
    }
}
