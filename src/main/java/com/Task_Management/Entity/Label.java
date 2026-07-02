package com.Task_Management.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="labels")

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder

public class Label {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id;
	
	@Column(nullable=false , unique = true)
	private String name;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	
}
