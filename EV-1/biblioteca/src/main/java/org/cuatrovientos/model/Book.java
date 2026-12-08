package org.cuatrovientos.model;

import java.time.LocalDate;

public class Book {

    private int id;
    private String title;
    private String author;
    private String startDate;
    private String endDate;
    private String rating; // Inicialmente estará vacía o null

    // Constructor vacío
    public Book() {
    }

    // Constructor completo
    public Book(int id, String title, String author, String startDate, String endDate, String rating) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.startDate = startDate;
        this.endDate = endDate;
        this.rating = rating;
    }

    // Getters y Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }

    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }

    public String getRating() { return rating; }
    public void setRating(String rating) { this.rating = rating; }
}