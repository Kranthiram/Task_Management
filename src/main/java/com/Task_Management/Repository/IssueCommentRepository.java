package com.Task_Management.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Task_Management.Entity.IssueComment;

@Repository
public interface IssueCommentRepository extends JpaRepository<IssueComment,Long> {

	List<IssueComment> findByIssueIdOrderByCreatedAtAsc(Long issueId);
}
