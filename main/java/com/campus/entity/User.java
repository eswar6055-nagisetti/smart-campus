package com.campus.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "users")
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role; // "ROLE_ADMIN" or "ROLE_STUDENT"
    
    @Column
    private String fullName;
    
    @Column
    private String email;
    
    @Column
    private String phone;
    
    @Column
    private String address;
}
