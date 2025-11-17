package com.shopperreview.entity;

import jakarta.persistence.*;

@Entity
public class Bookmark {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    @ManyToOne
    private Review review;

    private String note;

    public Bookmark() {}

    public Bookmark(User user, Review review, String note) {
        this.user = user;
        this.review = review;
        this.note = note;
    }

    // Getters and setters
    public Long getId() { return id; }
    public User getUser() { return user; }
    public Review getReview() { return review; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
}
