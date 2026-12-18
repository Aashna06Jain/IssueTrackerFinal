package com.its.issueservice.dto;

import com.its.issueservice.entity.*;
import lombok.Data;
import java.time.LocalDate;

// Issue details sent back to the client
@Data
public class IssueResponse {
    private Integer id;
    private String summary;
    private String description;
    private Integer project;
    private Integer assignee;
    private Integer createdBy;
    private Priority priority;
    private Status status;
    private IssueType type;
    private String sprint;
    private Integer storyPoint;
    private String tags;
    private LocalDate createdOn;
    private LocalDate lastUpdated;
}