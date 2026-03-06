package org.example.dz15.model;
import jakarta.persistence.*;
@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String author;
    private int publishYear;
    private String genre;
    private int pages;
    @Column(columnDefinition = "TEXT")
    private String description;
    public Book() {}
    public Book(String title, String author, int publishYear, String genre, int pages, String description) {
        this.title = title;
        this.author = author;
        this.publishYear = publishYear;
        this.genre = genre;
        this.pages = pages;
        this.description = description;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public int getPublishYear() { return publishYear; }
    public void setPublishYear(int publishYear) { this.publishYear = publishYear; }
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
    public int getPages() { return pages; }
    public void setPages(int pages) { this.pages = pages; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    @Override
    public String toString() {
        return String.format("ID: %d | '%s' - %s (%d р., %s, %d ст.)",
                id, title, author, publishYear, genre, pages);
    }
}