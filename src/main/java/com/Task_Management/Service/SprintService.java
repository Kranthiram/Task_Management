package com.Task_Management.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Task_Management.Entity.Issue;
import com.Task_Management.Entity.Sprint;
import com.Task_Management.Enum.IssueStatus;
import com.Task_Management.Enum.SprintState;
import com.Task_Management.Repository.IssueRepository;
import com.Task_Management.Repository.SprintRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SprintService {

	@Autowired
	private SprintRepository sprintRepo;
	
	@Autowired
	private IssueRepository issueRepo;
	
	public Sprint createSprint(Sprint sprint) {
		sprint.setSprintState(SprintState.PLANNED);
		return sprintRepo.save(sprint);
	}
	
	@Transactional
	public Issue assignSprintToIssue(Long sprintId, Long issueId) {
		Sprint sprint = sprintRepo.findById(sprintId).orElseThrow(()-> new RuntimeException("sprint not found"));
		Issue issue = issueRepo.findById(issueId).orElseThrow(()-> new RuntimeException("issue not found"));
		
		if(sprint.getSprintState() == SprintState.COMPLETED) {
			throw new RuntimeException("Cannot add this sprint into the task section");
		}
		
		issue.setSprintId(sprintId);
		return issueRepo.save(issue);
	}
	
	@Transactional
	public Sprint startSprint(Long sprintId) {
		Sprint sprint = sprintRepo.findById(sprintId).orElseThrow(()->new RuntimeException("Sprint not found"));
		
		if(sprint.getSprintState()!= SprintState.PLANNED) {
			throw new RuntimeException("Sprint cannot be started");
		}
		
		sprint.setSprintState(SprintState.ACTIVE);
		if(sprint.getStartDate()==null) {
			sprint.setStartDate(LocalDateTime.now());
		}
		
		return sprintRepo.save(sprint);
	}
	
	@Transactional
	public Sprint closeSprint(Long sprintId) {
		Sprint sprint = sprintRepo.findById(sprintId).orElseThrow(()-> new RuntimeException("sprint not found"));
		sprint.setSprintState(SprintState.COMPLETED);
		
		if(sprint.getEndDate()==null) {
			sprint.setEndDate(LocalDateTime.now());
		}
		
		List<Issue>issues = issueRepo.findBySprintId(sprintId);
		
		for(Issue i: issues) {
			if(!i.getIssueStatus().name().equals(IssueStatus.DONE)) {
				i.setSprintId(null);
				issueRepo.save(i);
			}
		}
		return sprintRepo.save(sprint);
	}
}
