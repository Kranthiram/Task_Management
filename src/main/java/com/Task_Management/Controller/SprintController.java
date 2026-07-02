package com.Task_Management.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Task_Management.Entity.Issue;
import com.Task_Management.Entity.Sprint;
import com.Task_Management.Service.SprintService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class SprintController {

	@Autowired
	private SprintService sprintService;
	
	@PostMapping("/create_sprint")
	public ResponseEntity<Sprint> createSprint(@RequestBody Sprint sprint){
		return ResponseEntity.ok(sprintService.createSprint(sprint));
	}
	
	@PutMapping("/assign/{sprintId}/{issueId}")
	public ResponseEntity<Issue> assignSprintToIssue(@PathVariable Long sprintId, @PathVariable Long issueId){
		return ResponseEntity.ok(sprintService.assignSprintToIssue(sprintId, issueId));
	}
	
	@PutMapping("/{sprintId}/start")
	public ResponseEntity<Sprint> startSprint(@PathVariable Long sprintId){
		return ResponseEntity.ok(sprintService.startSprint(sprintId));
	}
	
	@PutMapping("/{sprintId}/close")
	public ResponseEntity<Sprint>closeSprint(@PathVariable Long sprintId){
		return ResponseEntity.ok(sprintService.closeSprint(sprintId));
	}
}
