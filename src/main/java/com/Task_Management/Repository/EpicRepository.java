package com.Task_Management.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Task_Management.Entity.Epic;

@Repository
public interface EpicRepository extends JpaRepository<Epic, Long> {

}