package com.Task_Management.Repository;

import java.util. List;

import org.springframework.data.jpa.repository. JpaRepository;
import org.springframework.stereotype.Repository;

import com.Task_Management.Entity.BoardColumn;

@Repository
public interface BoardColumnRepository extends JpaRepository<BoardColumn, Long>{

List<BoardColumn>findByBoardIdOrderByPosition(Long boardId);

}