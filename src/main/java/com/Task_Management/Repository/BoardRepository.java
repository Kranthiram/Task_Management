package com.Task_Management.Repository;

import java.util.Optional;

import org. springframework.data. jpa. repository. JpaRepository;
import org.springframework. stereotype.Repository;
import com. Task_Management. Entity. Board;

	@Repository
	public interface BoardRepository extends JpaRepository<Board, Long> {
	Optional<Board>findByProjectKey(String projectKey);

}

