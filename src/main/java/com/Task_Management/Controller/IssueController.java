package com.Task_Management.Controller;

import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Task_Management.Entity.Issue;
import com.Task_Management.Entity.IssueComment;
import com.Task_Management.Entity.Sprint;
import com.Task_Management.Enum.IssueStatus;
import com.Task_Management.Service.IssueService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/issues")
@RequiredArgsConstructor
public class IssueController {

    @Autowired
    private IssueService issueService;


    
    @PostMapping("/create_issue")
    public ResponseEntity<String> createIssue(
            @RequestBody Issue issue,
            @RequestParam(required = false)
            Set<String> labels) {

        issueService.createIssue(
                issue,
                labels);

        return ResponseEntity.ok(
                "Task got generated");
    }



    @PostMapping("/{id}/addComments")
    public ResponseEntity<IssueComment> addComment(
            @PathVariable Long id,
            @RequestBody String body) {

        return ResponseEntity.ok(
                issueService.addComment(
                        id,
                        body));
    }



    @GetMapping("/{id}")
    public ResponseEntity<Issue> getIssueById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                issueService.getIssueById(id));
    }



    @GetMapping("/assignee")
    public ResponseEntity<List<Issue>>
    getIssueByAssigneeEmail(
            @RequestParam String email) {

        return ResponseEntity.ok(
                issueService
                        .getIssueByAssigneeEmail(email));
    }



    @PutMapping("/{id}/status")
    public ResponseEntity<Issue> updateIssueStatus(
            @PathVariable Long id,
            @RequestParam IssueStatus issueStatus) {

        return ResponseEntity.ok(
                issueService.updateIssueStatus(
                        id,
                        issueStatus));
    }



    @PostMapping("/sprint")
    public ResponseEntity<Sprint> createSprint(
            @RequestBody Sprint sprint) {

        return ResponseEntity.ok(
                issueService.createSprint(sprint));
    }



    @PostMapping("/search")
    public ResponseEntity<List<Issue>> search(
            @RequestBody Map<String, String> filters) {

        return ResponseEntity.ok(
                issueService.search(filters));
    }



    @DeleteMapping(
            "/{issueId}/comments/{commentId}")
    public ResponseEntity<String> deleteComment(
            @PathVariable Long issueId,
            @PathVariable Long commentId) {

        issueService.deleteComment(
                issueId,
                commentId);

        return ResponseEntity.ok(
                "Comment deleted successfully");
    }
}