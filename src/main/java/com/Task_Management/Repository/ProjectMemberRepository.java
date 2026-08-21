package com.Task_Management.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Task_Management.Entity.ProjectMember;

@Repository
public interface ProjectMemberRepository extends JpaRepository<ProjectMember, Long> {

    List<ProjectMember> findByProjectId(Long projectId);

    List<ProjectMember> findByUserEmail(String userEmail);

    Optional<ProjectMember> findByProjectIdAndUserEmail(
            Long projectId,
            String userEmail
    );

    boolean existsByProjectIdAndUserEmail(
            Long projectId,
            String userEmail
    );
}
