package com.Task_Management.Security;

import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.Task_Management.Entity.UserAuth;
import com.Task_Management.Enum.Permission;
import com.Task_Management.Repository.UserAuthRepository;

@Service
public class CustomUserDetailsService
        implements UserDetailsService {

    @Autowired
    private UserAuthRepository userAuthRepo;

    @Override
    public UserDetails loadUserByUsername(
            String userOfficialEmail) {

        UserAuth user = userAuthRepo
                .findByUserOfficialEmail(userOfficialEmail)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Set<Permission> permissions =
                RoleBasedPermission
                        .getRoleBasedPermission()
                        .getOrDefault(
                                user.getRole(),
                                Set.of()
                        );

        return new org.springframework.security.core.userdetails.User(
                user.getUserOfficialEmail(),
                user.getPassword(),
                permissions.stream()
                        .map(permission ->
                                new SimpleGrantedAuthority(
                                        permission.name()
                                ))
                        .collect(Collectors.toSet())
        );
    }
}
