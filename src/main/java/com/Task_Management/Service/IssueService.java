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
import com.Task_Management.Repository.IssueCommentRepository;
import com.Task_Management.Repository.IssueRepository;
import com.Task_Management.Repository.LabelRepository;
import com.Task_Management.Repository.SprintRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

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
	
	private String generateIssueKey(Long id) {
		return "PROJECT-"+id;
	}
	
	@Transactional
	public Issue createIssue(Issue issue,Set<String>labelNames) {
		issue.setIssueType(issue.getIssueType()!=null ? issue.getIssueType() : IssueType.TASK);
		issue.setPriority(issue.getPriority()!=null ? issue.getPriority() : IssuePriority.MEDIUM);
		issue.setIssueStatus(IssueStatus.OPEN);
		
		if(labelNames != null) {
		for(String name : labelNames) {
			Label label = labelRepo.findByName(name).orElseThrow(() -> new RuntimeException("Label not found"));
			issue.getLabels().add(label);
		}
		}
		Issue saved = issueRepo.save(issue);
		
		saved.setIssueKey(generateIssueKey(saved.getId()));
		return issueRepo.save(saved);
	}
	
	@Transactional
	public IssueComment addComment(Long issueId, String authorEmail, String body) {
		Issue issue = getIssueById(issueId);
		
		IssueComment comment = new IssueComment();
		
		comment.setIssueId(issue.getId());
		comment.setAuthorEmail(authorEmail);
		comment.setBody(body);
		
		return issueCommentRepo.save(comment);
	}
	
	public Issue getIssueById(Long id) {
		return issueRepo.findById(id).orElseThrow(()->new RuntimeException("issue not found"));
	}
	
	public List<Issue>getIssueByAssigneeEmail(String assigneeEmail){
		return issueRepo.findByAssigneeEmail(assigneeEmail);
		
	}
	
	public Issue updateIssueStatus(Long id, IssueStatus issueStatus) {

	    Issue issue = getIssueById(id);

	    if (issueStatus == null) {
	        throw new RuntimeException("Status cannot be empty");
	    }

	    issue.setIssueStatus(issueStatus);
	    return issueRepo.save(issue);
	}
	
	@Transactional
	public Sprint createSprint(Sprint sprint) {
		if(sprint.getSprintState()==null) {
			sprint.setSprintState(SprintState.PLANNED);
		}
		
		return sprintRepo.save(sprint);
	}
	
	public List<Issue>search(Map<String,String>filters){
		if(filters.containsValue("assignee")) {
			return getIssueByAssigneeEmail(filters.get("assignee"));
		}
		
		if(filters.containsKey("sprint")) {
			Long sprintId = Long.valueOf(filters.get("sprint"));
		}
		
		if(filters.containsKey("issueStatus")) {
			try {
				IssueStatus status = IssueStatus.valueOf(filters.get("issueStatus").toUpperCase());
				return issueRepo.findByIssueStatus(status);
			}catch(Exception e) {
				throw new RuntimeException("Invalid IssueStatus");
			}
		}
		return issueRepo.findAll();
	}
	
	
}


