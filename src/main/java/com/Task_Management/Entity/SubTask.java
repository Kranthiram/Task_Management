package com.Task_Management.Entity;

import com.Task_Management.Enum.IssueStatus;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="sub_tasks")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SubTask {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	private Long parentIssueId;
	private String taskTitle;
	
	@Enumerated(EnumType.STRING)
	private IssueStatus issueStatus;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getParentIssueId() {
		return parentIssueId;
	}

	public void setParentIssueId(Long parentIssueId) {
		this.parentIssueId = parentIssueId;
	}

	public String getTaskTitle() {
		return taskTitle;
	}

	public void setTaskTitle(String taskTitle) {
		this.taskTitle = taskTitle;
	}

	public IssueStatus getIssueStatus() {
		return issueStatus;
	}

	public void setIssueStatus(IssueStatus issueStatus) {
		this.issueStatus = issueStatus;
	}
	
	
}
