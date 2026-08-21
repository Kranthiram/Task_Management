package com.Task_Management.Service;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Task_Management.Entity.Issue;
import com.Task_Management.Entity.IssueComment;
import com.Task_Management.Entity.Label;
import com.Task_Management.Entity.Sprint;
import com.Task_Management.Enum.IssuePriority;
import com.Task_Management.Enum.IssueStatus;
import com.Task_Management.Enum.IssueType;
import com.Task_Management.Enum.SprintState;
import com.Task_Management.Exception.BadRequestException;
import com.Task_Management.Exception.ResourceNotFoundException;
import com.Task_Management.Repository.IssueCommentRepository;
import com.Task_Management.Repository.IssueRepository;
import com.Task_Management.Repository.LabelRepository;
import com.Task_Management.Repository.SprintRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import com.Task_Management.Exception.ForbiddenException;


@Service
@RequiredArgsConstructor
public class IssueService {

    @Autowired
    private IssueRepository issueRepo;

    @Autowired
    private IssueCommentRepository issueCommentRepo;

    @Autowired
    private LabelRepository labelRepo;

    @Autowired
    private SprintRepository sprintRepo;

    @Autowired
    private ProjectAccessService projectAccessService;
    
    

    private String generateIssueKey(Long id) {
        return "PROJECT-" + id;
    }


    @Transactional
    public Issue createIssue(
            Issue issue,
            Set<String> labelNames) {

        if (issue.getProjectId() == null) {
            throw new BadRequestException(
                    "Project ID is required");
        }

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        if (authentication == null ||
            !authentication.isAuthenticated()) {

            throw new ForbiddenException(
                    "Authentication required");
        }

        String userEmail =
                authentication.getName();

        // Check that logged-in user belongs
        // to the requested project
        projectAccessService.checkProjectMembership(
                issue.getProjectId(),
                userEmail
        );

        // Reporter should come from JWT,
        // not from the request body
        issue.setReporterEmail(userEmail);

        issue.setIssueType(
                issue.getIssueType() != null
                        ? issue.getIssueType()
                        : IssueType.TASK
        );

        issue.setPriority(
                issue.getPriority() != null
                        ? issue.getPriority()
                        : IssuePriority.MEDIUM
        );

        issue.setIssueStatus(IssueStatus.OPEN);

        if (labelNames != null) {

            for (String name : labelNames) {

                Label label = labelRepo
                        .findByName(name)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Label not found: "
                                        + name));

                issue.getLabels().add(label);
            }
        }

        issue.setIssueKey(
                "PROJECT-" + System.currentTimeMillis());

        return issueRepo.save(issue);
    }


    @Transactional
    public IssueComment addComment(
            Long issueId,
            String body) {

        Issue issue = getIssueById(issueId);

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        if (authentication == null ||
            !authentication.isAuthenticated()) {

            throw new ForbiddenException(
                    "Authentication required");
        }

        String userEmail =
                authentication.getName();

        if (body == null ||
            body.trim().isEmpty()) {

            throw new BadRequestException(
                    "Comment body cannot be empty");
        }

        IssueComment comment =
                new IssueComment();

        comment.setIssueId(issue.getId());
        comment.setAuthorEmail(userEmail);
        comment.setBody(body);

        return issueCommentRepo.save(comment);
    }


    @Transactional
    public void deleteComment(
            Long issueId,
            Long commentId) {

        getIssueById(issueId);


        IssueComment comment =
                issueCommentRepo.findById(commentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Comment not found with id: "
                                + commentId));


        if (!comment.getIssueId()
                .equals(issueId)) {

            throw new BadRequestException(
                    "Comment does not belong to this issue");
        }


        issueCommentRepo.delete(comment);
    }


    public Issue getIssueById(Long id) {

        Issue issue = issueRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Issue not found with id: "
                                + id));

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        if (authentication == null ||
            !authentication.isAuthenticated()) {

            throw new ForbiddenException(
                    "Authentication required");
        }

        String userEmail =
                authentication.getName();

        projectAccessService.checkProjectMembership(
                issue.getProjectId(),
                userEmail
        );

        return issue;
    }


    public List<Issue> getIssueByAssigneeEmail(
            String assigneeEmail) {

        if (assigneeEmail == null ||
            assigneeEmail.trim().isEmpty()) {

            throw new BadRequestException(
                    "Assignee email cannot be empty");
        }


        return issueRepo.findByAssigneeEmail(
                assigneeEmail);
    }


    public Issue updateIssueStatus(
            Long id,
            IssueStatus issueStatus) {

        Issue issue =
                getIssueById(id);


        if (issueStatus == null) {

            throw new BadRequestException(
                    "Status cannot be empty");
        }


        issue.setIssueStatus(
                issueStatus);

        return issueRepo.save(issue);
    }


    @Transactional
    public Sprint createSprint(
            Sprint sprint) {

        if (sprint.getSprintState() == null) {

            sprint.setSprintState(
                    SprintState.PLANNED);
        }


        return sprintRepo.save(sprint);
    }


    public List<Issue> search(
            Map<String, String> filters) {

        if (filters == null ||
            filters.isEmpty()) {

            return issueRepo.findAll();
        }


        if (filters.containsKey("assignee")) {

            return getIssueByAssigneeEmail(
                    filters.get("assignee"));
        }


        if (filters.containsKey("sprint")) {

            try {

                Long sprintId =
                        Long.valueOf(
                                filters.get("sprint"));

                // Sprint filtering is not currently
                // implemented in the original service.

            } catch (NumberFormatException e) {

                throw new BadRequestException(
                        "Invalid sprint id");
            }
        }


        if (filters.containsKey("issueStatus")) {

            try {

                IssueStatus status =
                        IssueStatus.valueOf(
                                filters
                                .get("issueStatus")
                                .toUpperCase()
                        );

                return issueRepo
                        .findByIssueStatus(status);

            } catch (IllegalArgumentException e) {

                throw new BadRequestException(
                        "Invalid IssueStatus");
            }
        }


        return issueRepo.findAll();
    }
}