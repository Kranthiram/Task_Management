package com.Task_Management.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Task_Management.Entity.UserProfileUpdate;

@Repository
public interface UserProfileUpdateRepository extends JpaRepository<UserProfileUpdate, Long> {

	Optional<UserProfileUpdate>findByUserOfficialEmail(String userOfficialEmail);
	Optional<UserProfileUpdate>findByPersonalEmail(String personalEmail);
	
}
