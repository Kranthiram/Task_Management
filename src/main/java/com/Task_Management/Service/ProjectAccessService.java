package com.Task_Management.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Task_Management.Exception.ForbiddenException;
import com.Task_Management.Repository.ProjectMemberRepository;

@Service
public class ProjectAccessService {

    @Autowired
    private ProjectMemberRepository projectMemberRepo;

    public void checkProjectMembership(
            Long projectId,
            String userEmail) {

        boolean isMember =
                projectMemberRepo
                        .existsByProjectIdAndUserEmail(
                                projectId,
                                userEmail);

        if (!isMember) {

            throw new ForbiddenException(
                    "You are not a member of this project");
        }
    }
}