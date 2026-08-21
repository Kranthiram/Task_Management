package com.Task_Management.Entity;


import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import com.Task_Management.Enum.IssuePriority;
import com.Task_Management.Enum.IssueStatus;
import com.Task_Management.Enum.IssueType;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="issues",indexes= {@Index(name="idx_issue_key",columnList="issueKey"),
								@Index(name="idx_issue_assign",columnList="assigneeEmail")})
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Issue {

	@Id
	@GeneratedValue(strategy=GenerationType. IDENTITY)
	private Long id;

	@Column(unique=true)
	private String issueKey;

	@Column(nullable=false)
	private String issueTitle;

	@Column(nullable=false, length=5000) 
	private String issueDescription;
	
	@Enumerated (EnumType.STRING)
	private IssueType issueType;
	
	@Enumerated(EnumType.STRING)
	private IssuePriority priority;
	
	@Enumerated(EnumType.STRING)
	private IssueStatus issueStatus;
	
	private String assigneeEmail;
	private String reporterEmail;
	
	@Column(name = "project_id", nullable = false)
	private Long projectId;
	
	private Long sprintId;
	private Long epicId;
	
	private LocalDateTime createdAt = LocalDateTime.now();
	private LocalDateTime udatedAt = LocalDateTime.now();
	private LocalDateTime dueDate;
	public Long getId() {
		return id;
	}
	
	@ManyToMany(fetch=FetchType.LAZY)
	@JoinTable(name="issue_labels",joinColumns=@JoinColumn(name="issue_id"),
								   inverseJoinColumns=@JoinColumn(name="label_id"))
	private Set<Label> labels = new HashSet<>();
	
	public void setId(Long id) {
		this.id = id;
	}
	public String getIssueTitle() {
		return issueTitle;
	}
	public void setIssueTitle(String issueTitle) {
		this.issueTitle = issueTitle;
	}
	public String getIssueDescription() {
		return issueDescription;
	}
	public void setIssueDescription(String issueDescription) {
		this.issueDescription = issueDescription;
	}
	public IssueType getIssueType() {
		return issueType;
	}
	public void setIssueType(IssueType issueType) {
		this.issueType = issueType;
	}
	public IssuePriority getPriority() {
		return priority;
	}
	public void setPriority(IssuePriority priority) {
		this.priority = priority;
	}
	public IssueStatus getIssueStatus() {
		return issueStatus;
	}
	public void setIssueStatus(IssueStatus issueStatus) {
		this.issueStatus = issueStatus;
	}
	
	public String getIssueKey() {
		return issueKey;
	}
	public void setIssueKey(String issueKey) {
		this.issueKey = issueKey;
	}
	public String getAssigneeEmail() {
		return assigneeEmail;
	}
	public void setAssigneeEmail(String assigneeEmail) {
		this.assigneeEmail = assigneeEmail;
	}
	public String getReporterEmail() {
		return reporterEmail;
	}
	public void setReporterEmail(String reporterEmail) {
		this.reporterEmail = reporterEmail;
	}
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
	public LocalDateTime getUdatedAt() {
		return udatedAt;
	}
	public void setUdatedAt(LocalDateTime udatedAt) {
		this.udatedAt = udatedAt;
	}
	public LocalDateTime getDueDate() {
		return dueDate;
	}
	public void setDueDate(LocalDateTime dueDate) {
		this.dueDate = dueDate;
	}
	public Set<Label> getLabels() {
		return labels;
	}
	public void setLabels(Set<Label> labels) {
		this.labels = labels;
	}
	public Long getSprintId() {
		return sprintId;
	}
	public void setSprintId(Long sprintId) {
		this.sprintId = sprintId;
	}
	public Long getEpicId() {
		return epicId;
	}
	public void setEpicId(Long epicId) {
		this.epicId = epicId;
	}
	
	public Long getProjectId() {
	    return projectId;
	}
	public void setProjectId(Long projectId) {
	    this.projectId = projectId;
	}
	
	
	
}
