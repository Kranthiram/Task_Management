package com.Task_Management.Security;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.Task_Management.Entity.UserAuth;
import com.Task_Management.Enum.Permission;
import com.Task_Management.Repository.UserAuthRepository;

@Service
public abstract class CustomUserDetailsService implements UserDetailsService {

	@Autowired
	public UserAuthRepository userAuthRepo;
	
	public UserDetails loaduserByEmail(String userOfficialEmail) throws Exception {
		
		UserAuth user = userAuthRepo.findByUserOfficialEmail(userOfficialEmail).orElseThrow(()-> new RuntimeException("User not found"));
		
		Set<Permission> perms = RoleBasedPermission.getRoleBasedPermission().get(user.getRole());
		
		return new org.springframework.security.core.userdetails.User(user.getUserOfficialEmail(),user.getPassword(),null);
		
		
	}
}
