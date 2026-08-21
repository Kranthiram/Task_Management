package com.Task_Management.Entity;
import java.util.HashSet;
import java.util.Set;

import com.Task_Management.Enum.IssueStatus;
import com.Task_Management.Enum.Role;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "workflow_transactions")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WorkFlowTransaction {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;

	@Enumerated(EnumType.STRING)
	@Column(name="from_status")
	private IssueStatus fromStatus;

	@Enumerated(EnumType.STRING)
	@Column(name="to_status")
	private IssueStatus toStatus;
	
	private String actionName;
	@ElementCollection(fetch = FetchType.EAGER)
	@CollectionTable(
	    name = "workflow_roles",
	    joinColumns = @JoinColumn(name = "transaction_id")
	)
	@Column(name = "role")
	@Enumerated(EnumType.STRING)
	private Set<Role> allowedRole = new HashSet<>();
	
	@ManyToOne
	@JoinColumn(name = "workflow_id")
	private WorkFlow workFlow;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}


	public IssueStatus getFromStatus() {
		return fromStatus;
	}

	public void setFromStatus(IssueStatus fromStatus) {
		this.fromStatus = fromStatus;
	}

	public IssueStatus getToStatus() {
		return toStatus;
	}

	public void setToStatus(IssueStatus toStatus) {
		this.toStatus = toStatus;
	}

	public String getActionName() {
		return actionName;
	}

	public void setActionName(String actionName) {
		this.actionName = actionName;
	}



	public Set<Role> getAllowedRole() {
		return allowedRole;
	}

	public void setAllowedRole(Set<Role> allowedRole) {
		this.allowedRole = allowedRole;
	}

	public WorkFlow getWorkFlow() {
		return workFlow;
	}

	public void setWorkFlow(WorkFlow workFlow) {
		this.workFlow = workFlow;
	}
	
	
	
}
