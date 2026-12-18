package com.its.issueservice.service;

import com.its.issueservice.dto.*;
import com.its.issueservice.entity.*;
import com.its.issueservice.exception.*;
import com.its.issueservice.repository.IssueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class IssueServiceImpl implements IssueService {

    @Autowired
    private IssueRepository issueRepository;

    // Create a new issue
    @Override
    public IssueResponse createIssue(IssueRequest request) {
        Issue issue = new Issue();
        issue.setSummary(request.getSummary());
        issue.setDescription(request.getDescription());
        issue.setProject(request.getProject());
        issue.setAssignee(request.getAssignee());
        issue.setCreatedBy(request.getCreatedBy());
        issue.setPriority(request.getPriority());
        issue.setType(request.getType());
        issue.setSprint(request.getSprint());
        issue.setStoryPoint(request.getStoryPoint());
        issue.setTags(request.getTags());

        // If status is not given, a new issue starts as OPEN
        if (request.getStatus() == null) {
            issue.setStatus(Status.OPEN);
        } else {
            issue.setStatus(request.getStatus());
        }

        // Dates are set by the server
        issue.setCreatedOn(LocalDate.now());
        issue.setLastUpdated(LocalDate.now());

        Issue saved = issueRepository.save(issue);
        return mapToResponse(saved);
    }

    // Get all issues
    @Override
    public List<IssueResponse> getAllIssues() {
        return issueRepository.findAll().stream().map(this::mapToResponse).toList();
    }

    // Get one issue by id
    @Override
    public IssueResponse getIssueById(Integer id) {
        Issue issue = issueRepository.findById(id)
                .orElseThrow(() -> new IssueNotFoundException("Issue not found with id: " + id));
        return mapToResponse(issue);
    }

    // Update only the fields that are sent
    @Override
    public IssueResponse updateIssue(Integer id, IssueUpdateRequest request) {
        Issue issue = issueRepository.findById(id)
                .orElseThrow(() -> new IssueNotFoundException("Issue not found with id: " + id));

        // If nothing is sent, there is nothing to update
        if (request.getSummary() == null && request.getDescription() == null
                && request.getPriority() == null && request.getStatus() == null
                && request.getAssignee() == null) {
            throw new InvalidIssueUpdateException("Provide at least one field to update");
        }

        if (request.getSummary() != null) {
            issue.setSummary(request.getSummary());
        }
        if (request.getDescription() != null) {
            issue.setDescription(request.getDescription());
        }
        if (request.getPriority() != null) {
            issue.setPriority(request.getPriority());
        }
        if (request.getStatus() != null) {
            issue.setStatus(request.getStatus());
        }
        if (request.getAssignee() != null) {
            issue.setAssignee(request.getAssignee());
        }

        // Record when it was changed
        issue.setLastUpdated(LocalDate.now());

        return mapToResponse(issueRepository.save(issue));
    }

    // Delete an issue (extra endpoint - objective mentions deleting issues)
    @Override
    public void deleteIssue(Integer id) {
        Issue issue = issueRepository.findById(id)
                .orElseThrow(() -> new IssueNotFoundException("Issue not found with id: " + id));
        issueRepository.delete(issue);
    }

    // Get all issues of a project
    @Override
    public List<IssueResponse> getIssuesByProject(Integer projectId) {
        return issueRepository.findByProject(projectId).stream().map(this::mapToResponse).toList();
    }

    // Get all issues created by a project owner
    @Override
    public List<IssueResponse> getIssuesByOwner(Integer ownerId) {
        return issueRepository.findByCreatedBy(ownerId).stream().map(this::mapToResponse).toList();
    }

    // Get all issues assigned to a user
    @Override
    public List<IssueResponse> getIssuesByAssignee(Integer assigneeId) {
        return issueRepository.findByAssignee(assigneeId).stream().map(this::mapToResponse).toList();
    }

    // Convert Issue entity to IssueResponse
    private IssueResponse mapToResponse(Issue issue) {
        IssueResponse response = new IssueResponse();
        response.setId(issue.getId());
        response.setSummary(issue.getSummary());
        response.setDescription(issue.getDescription());
        response.setProject(issue.getProject());
        response.setAssignee(issue.getAssignee());
        response.setCreatedBy(issue.getCreatedBy());
        response.setPriority(issue.getPriority());
        response.setStatus(issue.getStatus());
        response.setType(issue.getType());
        response.setSprint(issue.getSprint());
        response.setStoryPoint(issue.getStoryPoint());
        response.setTags(issue.getTags());
        response.setCreatedOn(issue.getCreatedOn());
        response.setLastUpdated(issue.getLastUpdated());
        return response;
    }
}