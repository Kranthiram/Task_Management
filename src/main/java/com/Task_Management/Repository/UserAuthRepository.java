package com.Task_Management.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Task_Management.Entity.UserAuth;

public interface UserAuthRepository extends JpaRepository<UserAuth,Long> {

	Optional<UserAuth>findByUserOfficialEmail(String userOfficialEmail);
	Optional<UserAuth>findByResetToken(String resetToken);
}
