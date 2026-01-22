package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "restUser")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    // ===== Getter & Setter for id =====
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    // ===== Getter & Setter for name =====
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // ===== Getter & Setter for email =====
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
