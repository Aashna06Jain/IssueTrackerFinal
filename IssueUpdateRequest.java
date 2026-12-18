package com.its.issueservice.dto;

import com.its.issueservice.entity.*;
import jakarta.validation.constraints.Positive;
import lombok.Data;

// Data sent to update an issue - send only the fields you want to change
@Data
public class IssueUpdateRequest {
    private String summary;
    private String description;
    private Priority priority;
    private Status status;

    @Positive(message = "Assignee ID must be positive")
    private Integer assignee;
}