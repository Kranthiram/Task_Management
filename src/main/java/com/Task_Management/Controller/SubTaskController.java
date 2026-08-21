package com.Task_Management.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Task_Management.Entity.SubTask;
import com.Task_Management.Service.SubTaskService;

@RestController
@RequestMapping("/api/subtasks")
public class SubTaskController {

    @Autowired
    private SubTaskService subTaskService;

    @PostMapping
    public ResponseEntity<SubTask> createSubTask(
            @RequestBody SubTask subTask) {

        return ResponseEntity.ok(
                subTaskService.createSubTask(subTask)
        );
    }

    @GetMapping
    public ResponseEntity<List<SubTask>> getAllSubTasks() {

        return ResponseEntity.ok(
                subTaskService.getAllSubTasks()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<SubTask> getSubTaskById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                subTaskService.getSubTaskById(id)
        );
    }

    @GetMapping("/issue/{parentIssueId}")
    public ResponseEntity<List<SubTask>> getSubTasksByParentIssue(
            @PathVariable Long parentIssueId) {

        return ResponseEntity.ok(
                subTaskService.getSubTasksByParentIssue(parentIssueId)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<SubTask> updateSubTask(
            @PathVariable Long id,
            @RequestBody SubTask subTask) {

        return ResponseEntity.ok(
                subTaskService.updateSubTask(id, subTask)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteSubTask(
            @PathVariable Long id) {

        subTaskService.deleteSubTask(id);

        return ResponseEntity.ok(
                "SubTask deleted successfully"
        );
    }
}
