package com.talenthub;
import jakarta.persistence.*;
@Entity @Table(uniqueConstraints=@UniqueConstraint(columnNames={"projectId","studentId"})) public class Proposal {@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public Long projectId; public Long studentId; @Column(length=2000) public String message; public long amount; public String status="PENDING";}
