package com.Task_Management.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Task_Management.Entity.SubTask;
import com.Task_Management.Enum.IssueStatus;
import com.Task_Management.Repository.SubTaskRepository;

@Service
public class SubTaskService {

    @Autowired
    private SubTaskRepository subTaskRepo;

    public SubTask createSubTask(SubTask subTask) {

        if (subTask.getParentIssueId() == null) {
            throw new RuntimeException("Parent issue ID cannot be null");
        }

        if (subTask.getTaskTitle() == null ||
            subTask.getTaskTitle().trim().isEmpty()) {

            throw new RuntimeException("Task title cannot be empty");
        }

        if (subTask.getIssueStatus() == null) {
            subTask.setIssueStatus(IssueStatus.OPEN);
        }

        return subTaskRepo.save(subTask);
    }

    public List<SubTask> getAllSubTasks() {
        return subTaskRepo.findAll();
    }

    public SubTask getSubTaskById(Long id) {

        return subTaskRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("SubTask not found"));
    }

    public List<SubTask> getSubTasksByParentIssue(Long parentIssueId) {

        return subTaskRepo.findByParentIssueId(parentIssueId);
    }

    public SubTask updateSubTask(Long id, SubTask updatedSubTask) {

        SubTask existingSubTask = getSubTaskById(id);

        if (updatedSubTask.getTaskTitle() == null ||
            updatedSubTask.getTaskTitle().trim().isEmpty()) {

            throw new RuntimeException("Task title cannot be empty");
        }

        existingSubTask.setParentIssueId(
                updatedSubTask.getParentIssueId()
        );

        existingSubTask.setTaskTitle(
                updatedSubTask.getTaskTitle()
        );

        if (updatedSubTask.getIssueStatus() != null) {
            existingSubTask.setIssueStatus(
                    updatedSubTask.getIssueStatus()
            );
        }

        return subTaskRepo.save(existingSubTask);
    }

    public void deleteSubTask(Long id) {

        if (!subTaskRepo.existsById(id)) {
            throw new RuntimeException("SubTask not found");
        }

        subTaskRepo.deleteById(id);
    }
}
