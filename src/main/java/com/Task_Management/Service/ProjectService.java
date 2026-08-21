package com.Task_Management.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Task_Management.Entity.Project;
import com.Task_Management.Exception.BadRequestException;
import com.Task_Management.Exception.ConflictException;
import com.Task_Management.Exception.ResourceNotFoundException;
import com.Task_Management.Repository.ProjectRepository;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepo;


    public Project createProject(Project project) {

        if (project.getProjectKey() == null ||
            project.getProjectKey().trim().isEmpty()) {

            throw new BadRequestException(
                    "Project key cannot be empty");
        }


        if (project.getName() == null ||
            project.getName().trim().isEmpty()) {

            throw new BadRequestException(
                    "Project name cannot be empty");
        }


        if (project.getStatus() == null) {

            throw new BadRequestException(
                    "Project status is required");
        }


        if (projectRepo.existsByProjectKey(
                project.getProjectKey())) {

            throw new ConflictException(
                    "Project already exists with key: "
                    + project.getProjectKey());
        }


        return projectRepo.save(project);
    }


    public List<Project> getAllProjects() {

        return projectRepo.findAll();
    }


    public Project getProjectById(Long id) {

        return projectRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found with id: "
                                + id));
    }


    public Project getProjectByKey(String projectKey) {

        return projectRepo.findByProjectKey(projectKey)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found with key: "
                                + projectKey));
    }


    public Project updateProject(
            Long id,
            Project updatedProject) {

        Project project = getProjectById(id);


        if (updatedProject.getName() == null ||
            updatedProject.getName().trim().isEmpty()) {

            throw new BadRequestException(
                    "Project name cannot be empty");
        }


        project.setName(
                updatedProject.getName());

        project.setDescription(
                updatedProject.getDescription());


        if (updatedProject.getStatus() != null) {

            project.setStatus(
                    updatedProject.getStatus());
        }


        project.setStartDate(
                updatedProject.getStartDate());

        project.setEndDate(
                updatedProject.getEndDate());

        project.setCreatedBy(
                updatedProject.getCreatedBy());


        return projectRepo.save(project);
    }


    public void deleteProject(Long id) {

        if (!projectRepo.existsById(id)) {

            throw new ResourceNotFoundException(
                    "Project not found with id: "
                    + id);
        }


        projectRepo.deleteById(id);
    }
}