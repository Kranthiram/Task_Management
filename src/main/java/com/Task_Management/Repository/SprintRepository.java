package com.Task_Management.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Task_Management.Entity.Sprint;
import com.Task_Management.Enum.SprintState;

@Repository
public interface SprintRepository extends JpaRepository<Sprint,Long>{

	List<Sprint> findByProjectId(Long projectId);
	List<Sprint> findBySprintState(SprintState sprintState);
}
