package com.project.devconnect.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;



@Entity
@Table(name = "users")
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;

    @Column(nullable = false, length = 100)
    private String name;
    @Column(nullable = false, length = 255, unique = true)
    private String email;
    @Column(nullable = false)
    private String password;

    private String headline;

    private String bio;

    private String location;

    private String company;

    private String profileImage;

    @Column(length = 1000)
    private String skills;
}