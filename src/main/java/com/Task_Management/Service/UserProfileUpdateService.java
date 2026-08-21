package com.Task_Management.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Task_Management.DTO.UserProfileUpdateDTO;
import com.Task_Management.Entity.UserProfileUpdate;
import com.Task_Management.Repository.UserProfileUpdateRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserProfileUpdateService {

	@Autowired
	private UserProfileUpdateRepository userProfileRepo;
	
	public UserProfileUpdateDTO updateProfile(UserProfileUpdateDTO userProfileUpdate) {
		UserProfileUpdate userProfile = new UserProfileUpdate();
		userProfile.setUserName(userProfileUpdate.userName);
		userProfile.setUserOfficialEmail(userProfileUpdate.userOfficialEmail);
		userProfile.setPersonalEmail(userProfileUpdate.personalEmail);
		userProfile.setDepartment(userProfileUpdate.department);
		userProfile.setDesignation(userProfileUpdate.designation);
		userProfile.setOrganizationName(userProfileUpdate.organizationName);
		userProfile.setActive(true);
		
		userProfileRepo.save(userProfile);
		return toDTO(userProfile);
	}
	
	public List<UserProfileUpdateDTO>getAllProfile(){
		return userProfileRepo.findAll().stream().map(this::toDTO).collect(Collectors.toList());
	}
	
	public UserProfileUpdateDTO getProfileByuserOfficialEmail(String userOfficialEmail) {
		UserProfileUpdate profile = userProfileRepo.findByUserOfficialEmail(userOfficialEmail)
									.orElseThrow(()-> new RuntimeException("user not found"));
		return toDTO(profile);
	}
	
	public UserProfileUpdateDTO getProfileByPersonalEmail(String personalEmail) {
		UserProfileUpdate profile = userProfileRepo.findByPersonalEmail(personalEmail)
									.orElseThrow(()-> new RuntimeException("user not found"));
		return toDTO(profile);
	}
	
	private UserProfileUpdateDTO toDTO(UserProfileUpdate userProfile) {
		
		UserProfileUpdateDTO dto = new UserProfileUpdateDTO();
		dto.setUserName(userProfile.getUserName());
		dto.setUserOfficialEmail(userProfile.getUserOfficialEmail());
		dto.setPersonalEmail(userProfile.getPersonalEmail());
		dto.setDepartment(userProfile.getDepartment());
		dto.setDesignation(userProfile.getDesignation());
		dto.setOrganizationName(userProfile.getOrganizationName());
		dto.setActive(userProfile.isActive());
		
		return dto;	
	}
}
