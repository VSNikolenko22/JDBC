package com.example.tanzel.model;

import java.math.BigDecimal;

public class Book {
    private Long id;
    private String title;
    private String author;
    private int publicationYear;
    private BigDecimal price;

    public Book() {
    }

    public Book(Long id, String title, String author, int publicationYear, BigDecimal price) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.publicationYear = publicationYear;
        this.price = price;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public int getPublicationYear() { return publicationYear; }
    public void setPublicationYear(int publicationYear) { this.publicationYear = publicationYear; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    @Override
    public String toString() {
        return "Book{id=%d, title='%s', author='%s', publicationYear=%d, price=%s}"
                .formatted(id, title, author, publicationYear, price);
    }
}
