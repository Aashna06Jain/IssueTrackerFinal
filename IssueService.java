package com.its.issueservice.service;

import com.its.issueservice.dto.*;
import java.util.List;

public interface IssueService {

    IssueResponse createIssue(IssueRequest request);

    List<IssueResponse> getAllIssues();

    IssueResponse getIssueById(Integer id);

    IssueResponse updateIssue(Integer id, IssueUpdateRequest request);

    void deleteIssue(Integer id);

    List<IssueResponse> getIssuesByProject(Integer projectId);

    List<IssueResponse> getIssuesByOwner(Integer ownerId);

    List<IssueResponse> getIssuesByAssignee(Integer assigneeId);
}