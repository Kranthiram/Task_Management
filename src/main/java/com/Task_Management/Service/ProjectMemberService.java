package com.Task_Management.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Task_Management.Entity.Project;
import com.Task_Management.Entity.ProjectMember;
import com.Task_Management.Entity.UserAuth;
import com.Task_Management.Enum.Role;
import com.Task_Management.Exception.BadRequestException;
import com.Task_Management.Exception.ConflictException;
import com.Task_Management.Exception.ResourceNotFoundException;
import com.Task_Management.Repository.ProjectMemberRepository;
import com.Task_Management.Repository.ProjectRepository;
import com.Task_Management.Repository.UserAuthRepository;

import jakarta.transaction.Transactional;

@Service
public class ProjectMemberService {

    @Autowired
    private ProjectMemberRepository memberRepo;

    @Autowired
    private ProjectRepository projectRepo;

    @Autowired
    private UserAuthRepository userRepo;

    public ProjectMember addMember(
            Long projectId,
            String userEmail,
            Role role) {

        Project project = projectRepo.findById(projectId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found with id: "
                                + projectId));


        UserAuth user = userRepo
                .findByUserOfficialEmail(userEmail)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with email: "
                                + userEmail));


        if (role == null) {

            throw new BadRequestException(
                    "Role is required");
        }


        if (memberRepo.existsByProjectIdAndUserEmail(
                projectId,
                userEmail)) {

            throw new ConflictException(
                    "User is already a member of this project");
        }


        ProjectMember member =
                new ProjectMember();

        member.setProjectId(
                project.getId());

        member.setUserEmail(
                user.getUserOfficialEmail());

        member.setRole(role);


        return memberRepo.save(member);
    }

    public List<ProjectMember> getProjectMembers(
            Long projectId) {

        projectRepo.findById(projectId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found with id: "
                                + projectId));


        return memberRepo.findByProjectId(
                projectId);
    }


    // ==========================================
    // GET USER PROJECTS
    // ==========================================

    public List<ProjectMember> getUserProjects(
            String userEmail) {

        userRepo.findByUserOfficialEmail(userEmail)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with email: "
                                + userEmail));


        return memberRepo.findByUserEmail(
                userEmail);
    }


    // ==========================================
    // GET MEMBER BY ID
    // ==========================================

    public ProjectMember getMemberById(Long id) {

        return memberRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project member not found with id: "
                                + id));
    }

    public ProjectMember updateRole(
            Long id,
            Role role) {

        if (role == null) {

            throw new BadRequestException(
                    "Role is required");
        }


        ProjectMember member =
                getMemberById(id);

        member.setRole(role);

        return memberRepo.save(member);
    }


    @Transactional
    public void removeMember(Long id) {

        ProjectMember member =
                getMemberById(id);

        memberRepo.delete(member);
    }
}