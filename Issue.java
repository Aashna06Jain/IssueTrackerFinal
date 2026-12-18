package com.its.issueservice.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

// Represents a row in the 'issue' table of issue_db
@Entity
@Data
public class Issue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String summary;

    private String description;

    // IDs from other services - plain numbers, not foreign keys
    @Column(nullable = false)
    private Integer project;     // project ID (Project Service)

    private Integer assignee;    // user ID of assignee (User Service)

    @Column(nullable = false)
    private Integer createdBy;   // user ID of project owner who created it

    // Enums stored as text (e.g. "HIGH"), shown as ENUM type in MySQL
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Priority priority;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private IssueType type;

    private String sprint;       // e.g. "Sprint 1"
    private Integer storyPoint;  // effort estimate, e.g. 3, 5, 8
    private String tags;         // comma separated, e.g. "frontend,login"

    // Set by the service, not by the client
    private LocalDate createdOn;
    private LocalDate lastUpdated;
}