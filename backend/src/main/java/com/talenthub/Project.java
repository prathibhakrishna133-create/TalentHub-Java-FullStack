package com.talenthub;
import jakarta.persistence.*;
@Entity public class Project {@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public Long clientId; public String title; @Column(length=4000) public String description; public String skills; public long budget; public String deadline; public String status="OPEN"; public Long studentId; @Column(length=2000) public String submission;}
