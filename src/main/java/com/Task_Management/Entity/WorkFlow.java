package com.Task_Management.Entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "work_flow")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WorkFlow {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(unique = true)
	private String name;
	
	@Column(length = 5000)
	private String description;
	
	@OneToMany(mappedBy="workFlow", cascade=CascadeType.ALL)
	private List<WorkFlowTransaction>transaction = new ArrayList<>();

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public List<WorkFlowTransaction> getTransaction() {
		return transaction;
	}

	public void setTransaction(List<WorkFlowTransaction> transaction) {
		this.transaction = transaction;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	


}
