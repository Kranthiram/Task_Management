package com.Task_Management.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Task_Management.DTO.UserProfileUpdateDTO;
import com.Task_Management.Service.UserProfileUpdateService;

@RestController
@RequestMapping("/api/user_profile")
public class UserProfileUpdateController {
	
	@Autowired
	private UserProfileUpdateService userProfileService;
	
	@PutMapping("/update/{officialEmail}")
	public ResponseEntity<UserProfileUpdateDTO>updateProfile(@RequestBody UserProfileUpdateDTO userProfileUpdate){
		return ResponseEntity.ok(userProfileService.updateProfile(userProfileUpdate));
	}
	
	@GetMapping("/profile/all")
	public ResponseEntity<List<UserProfileUpdateDTO>>getAllProfile(){
		return ResponseEntity.ok(userProfileService.getAllProfile());
	}
	
	@GetMapping("/{officialEmail}")
	public ResponseEntity<UserProfileUpdateDTO>getProfileByOfficialEmail(@PathVariable String userOfficialEmail){
		return ResponseEntity.ok(userProfileService.getProfileByuserOfficialEmail(userOfficialEmail));
	}

	@GetMapping("/{personalEmail}")
	public ResponseEntity<UserProfileUpdateDTO>getProfileByPersonalEmail(@PathVariable String userPersonalEmail){
		return ResponseEntity.ok(userProfileService.getProfileByPersonalEmail(userPersonalEmail));
	}
}
