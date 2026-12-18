package com.its.issueservice.dto;

import com.its.issueservice.entity.*;
import jakarta.validation.constraints.*;
import lombok.Data;

// Data sent to create a new issue
@Data
public class IssueRequest {

    @NotBlank(message = "Summary is required")
    private String summary;

    private String description;

    @NotNull(message = "Project ID is required")
    @Positive(message = "Project ID must be positive")
    private Integer project;

    // Optional - an issue can be created without an assignee
    @Positive(message = "Assignee ID must be positive")
    private Integer assignee;

    @NotNull(message = "Created by (owner ID) is required")
    @Positive(message = "Created by must be positive")
    private Integer createdBy;

    @NotNull(message = "Priority is required")
    private Priority priority;

    // Optional - if not sent, the issue starts as OPEN
    private Status status;

    @NotNull(message = "Type is required")
    private IssueType type;

    private String sprint;

    @PositiveOrZero(message = "Story point cannot be negative")
    private Integer storyPoint;

    private String tags;
}