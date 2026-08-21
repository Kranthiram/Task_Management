package com.Task_Management.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Task_Management.Entity.BoardCard;

@Repository
public interface BoardCardRepository extends JpaRepository<BoardCard, Long> {

    List<BoardCard> findByBoardIdAndBoardColumIdOrderByPosition(Long boardId, Long boardColumnId);

    long countByBoardIdAndBoardColumId(Long boardId, Long boardColumnId);

    Optional<BoardCard> findByIssueId(Long issueId);
}