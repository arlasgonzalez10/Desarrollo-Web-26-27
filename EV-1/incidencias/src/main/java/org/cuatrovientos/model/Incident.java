package org.cuatrovientos.model;

public class Incident {
    private int id;
    private String classroom;
    private String description;
    private String createdDate;
    private String status;
    private String resolution;

    public Incident() {
    }

    public Incident(int id, String classroom, String description, String createdDate, String status, String resolution) {
        this.id = id;
        this.classroom = classroom;
        this.description = description;
        this.createdDate = createdDate;
        this.status = status;
        this.resolution = resolution;
    }

    public int getId() { return id; }
    public String getClassroom() { return classroom; }
    public String getDescription() { return description; }
    public String getCreatedDate() { return createdDate; }
    public String getStatus() { return status; }
    public String getResolution() { return resolution; }

    public void setId(int id) { this.id = id; }
    public void setClassroom(String classroom) { this.classroom = classroom; }
    public void setDescription(String description) { this.description = description; }
    public void setCreatedDate(String createdDate) { this.createdDate = createdDate; }
    public void setStatus(String status) { this.status = status; }
    public void setResolution(String resolution) { this.resolution = resolution; }
}