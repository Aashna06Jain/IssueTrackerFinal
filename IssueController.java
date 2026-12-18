package com.its.issueservice.controller;

import com.its.issueservice.dto.*;
import com.its.issueservice.service.IssueService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/issues")
public class IssueController {

    @Autowired
    private IssueService issueService;

    // Get one issue by id
    @GetMapping("/{id}")
    public ResponseEntity<IssueResponse> getIssueById(@PathVariable Integer id) {
        return ResponseEntity.ok(issueService.getIssueById(id));
    }

    // Update an issue (only the fields sent)
    @PutMapping("/{id}")
    public ResponseEntity<IssueResponse> updateIssue(@PathVariable Integer id,
                                                     @Valid @RequestBody IssueUpdateRequest request) {
        return ResponseEntity.ok(issueService.updateIssue(id, request));
    }

    // Delete an issue
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteIssue(@PathVariable Integer id) {
        issueService.deleteIssue(id);
        return ResponseEntity.ok("Issue deleted successfully with id: " + id);
    }

    // Get all issues
    @GetMapping
    public ResponseEntity<List<IssueResponse>> getAllIssues() {
        return ResponseEntity.ok(issueService.getAllIssues());
    }

    // Create a new issue
    @PostMapping
    public ResponseEntity<IssueResponse> createIssue(@Valid @RequestBody IssueRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(issueService.createIssue(request));
    }

    // Get issues of a project
    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<IssueResponse>> getIssuesByProject(@PathVariable Integer projectId) {
        return ResponseEntity.ok(issueService.getIssuesByProject(projectId));
    }

    // Get issues created by an owner
    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<IssueResponse>> getIssuesByOwner(@PathVariable Integer ownerId) {
        return ResponseEntity.ok(issueService.getIssuesByOwner(ownerId));
    }

    // Get issues assigned to a user
    @GetMapping("/assignee/{assigneeId}")
    public ResponseEntity<List<IssueResponse>> getIssuesByAssignee(@PathVariable Integer assigneeId) {
        return ResponseEntity.ok(issueService.getIssuesByAssignee(assigneeId));
    }
}