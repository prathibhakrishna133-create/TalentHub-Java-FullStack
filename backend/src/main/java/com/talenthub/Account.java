package com.talenthub;
import jakarta.persistence.*;import com.fasterxml.jackson.annotation.JsonIgnore;
@Entity public class Account {@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public String name; @Column(unique=true) public String email; @JsonIgnore public String password; public String role; public String skills="";}
