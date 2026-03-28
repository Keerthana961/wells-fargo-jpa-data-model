package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;
@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String title;

    @ManyToOne
    private User user;

    public Course() {}

    public Course(String title, User user) {
        this.title = title;
        this.user = user;
    }

    public Long getId() { return id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}