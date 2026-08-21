package com.Task_Management.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Task_Management.Entity.ProjectMember;
import com.Task_Management.Enum.Role;
import com.Task_Management.Service.ProjectMemberService;

@RestController
@RequestMapping("/api/project-members")
public class ProjectMemberController {

    @Autowired
    private ProjectMemberService memberService;

    // Add user to project
    @PostMapping("/project/{projectId}")
    public ResponseEntity<ProjectMember> addMember(
            @PathVariable Long projectId,
            @RequestParam String userEmail,
            @RequestParam Role role) {

        return ResponseEntity.ok(
                memberService.addMember(
                        projectId,
                        userEmail,
                        role
                )
        );
    }

    // Get all members of a project
    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<ProjectMember>> getProjectMembers(
            @PathVariable Long projectId) {

        return ResponseEntity.ok(
                memberService.getProjectMembers(projectId)
        );
    }

    // Get all projects of a user
    @GetMapping("/user/{userEmail}")
    public ResponseEntity<List<ProjectMember>> getUserProjects(
            @PathVariable String userEmail) {

        return ResponseEntity.ok(
                memberService.getUserProjects(userEmail)
        );
    }

    // Get membership by ID
    @GetMapping("/{id}")
    public ResponseEntity<ProjectMember> getMemberById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                memberService.getMemberById(id)
        );
    }

    // Update project member role
    @PutMapping("/{id}/role")
    public ResponseEntity<ProjectMember> updateRole(
            @PathVariable Long id,
            @RequestParam Role role) {

        return ResponseEntity.ok(
                memberService.updateRole(id, role)
        );
    }

    // Remove member from project
    @DeleteMapping("/{id}")
    public ResponseEntity<String> removeMember(
            @PathVariable Long id) {

        memberService.removeMember(id);

        return ResponseEntity.ok(
                "Project member removed successfully"
        );
    }
}
