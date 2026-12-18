package com.its.issueservice.repository;

import com.its.issueservice.entity.Issue;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface IssueRepository extends JpaRepository<Issue, Integer> {

    // GET /api/issues/project/{projectId}
    List<Issue> findByProject(Integer project);

    // GET /api/issues/owner/{ownerId} - issues created by a project owner
    List<Issue> findByCreatedBy(Integer createdBy);

    // GET /api/issues/assignee/{assigneeId}
    List<Issue> findByAssignee(Integer assignee);
}