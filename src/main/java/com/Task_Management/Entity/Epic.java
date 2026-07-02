package com.Task_Management.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="epics")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Epic {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable=false)
	private String title;
	
	@Column(length=10000)
	private String summery;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getSummery() {
		return summery;
	}

	public void setSummery(String summery) {
		this.summery = summery;
	}
	
	
}
