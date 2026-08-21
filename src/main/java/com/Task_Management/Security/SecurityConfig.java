package com.Task_Management.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.Task_Management.Enum.Permission;

@Configuration
public class SecurityConfig {

    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config)
            throws Exception {

        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }

    @Bean
    public JwtAuthenticationFilter jwtAuthenticationFilter() {

        return new JwtAuthenticationFilter();
    }

    @Bean
    public SecurityFilterChain filterChain(
            HttpSecurity http,
            JwtAuthenticationFilter jwtAuthenticationFilter)
            throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .sessionManagement(session ->
                session.sessionCreationPolicy(
                    SessionCreationPolicy.STATELESS
                )
            )

            .authorizeHttpRequests(auth -> auth
                // PUBLIC AUTHENTICATION
                .requestMatchers(
                    "/api/userAuth/register",
                    "/api/userAuth/login",
                    "/api/userAuth/forgot_password",
                    "/api/userAuth/reset_password"
                ).permitAll()
                // ISSUE MANAGEMENT
                	.requestMatchers(
                    HttpMethod.POST,
                    "/api/issues/create_issue"
                )
                .hasAuthority(
                    Permission.ISSUE_CREATE.name()
                )

                .requestMatchers(
                    HttpMethod.GET,
                    "/api/issues/**"
                )
                .hasAuthority(
                    Permission.ISSUE_VIEW.name()
                )

                .requestMatchers(
                    HttpMethod.PUT,
                    "/api/issues/**"
                )
                .hasAuthority(
                    Permission.ISSUE_EDIT.name()
                )

                .requestMatchers(
                    HttpMethod.DELETE,
                    "/api/issues/**"
                )
                .hasAuthority(
                    Permission.ISSUE_DELETE.name()
                )
                // ISSUE COMMENTS
                .requestMatchers(
                    HttpMethod.POST,
                    "/api/issues/*/addComments"
                )
                .hasAuthority(
                    Permission.COMMENT_ADD.name()
                )

                .requestMatchers(
                    HttpMethod.DELETE,
                    "/api/issues/*/comments/**"
                )
                .hasAuthority(
                    Permission.COMMENT_DELETE.name()
                )
                // PROJECT MEMBER MANAGEMENT
                .requestMatchers(
                    HttpMethod.POST,
                    "/api/project-members/project/**"
                )
                .hasAuthority(
                    Permission.USER_MANAGES.name()
                )

                .requestMatchers(
                    HttpMethod.PUT,
                    "/api/project-members/**"
                )
                .hasAuthority(
                    Permission.USER_MANAGES.name()
                )

                .requestMatchers(
                    HttpMethod.DELETE,
                    "/api/project-members/**"
                )
                .hasAuthority(
                    Permission.USER_MANAGES.name()
                )

                .requestMatchers(
                    HttpMethod.GET,
                    "/api/project-members/**"
                )
                .authenticated()
                // PROJECT MANAGEMENT
 
                // Create Project
                .requestMatchers(
                    HttpMethod.POST,
                    "/api/projects"
                )
                .hasAuthority(
                    Permission.PROJECT_MANAGES.name()
                )

                // View Projects
                .requestMatchers(
                    HttpMethod.GET,
                    "/api/projects/**"
                )
                .authenticated()

                // Update Project
                .requestMatchers(
                    HttpMethod.PUT,
                    "/api/projects/**"
                )
                .hasAuthority(
                    Permission.PROJECT_MANAGES.name()
                )

                // Delete Project
                .requestMatchers(
                    HttpMethod.DELETE,
                    "/api/projects/**"
                )
                .hasAuthority(
                    Permission.PROJECT_MANAGES.name()
                )
                // BOARD MANAGEMENT

                // Create Board
                .requestMatchers(
                    HttpMethod.POST,
                    "/api/boards"
                )
                .hasAuthority(
                    Permission.BOARD_MANAGES.name()
                )

                // Create Column
                // Add Issue to Board
                .requestMatchers(
                    HttpMethod.POST,
                    "/api/boards/*/columns",
                    "/api/boards/*/columns/*/issues/*"
                )
                .hasAuthority(
                    Permission.BOARD_MANAGES.name()
                )

                // View Boards, Columns and Cards
                .requestMatchers(
                    HttpMethod.GET,
                    "/api/boards/**"
                )
                .authenticated()

                // Update Board
                // Update Column
                // Move Card
                // Reorder Cards
                .requestMatchers(
                    HttpMethod.PUT,
                    "/api/boards/**"
                )
                .hasAuthority(
                    Permission.BOARD_MANAGES.name()
                )

                // Delete Board
                // Delete Column
                // Delete Card
                .requestMatchers(
                    HttpMethod.DELETE,
                    "/api/boards/**"
                )
                .hasAuthority(
                    Permission.BOARD_MANAGES.name()
                )
                // EVERYTHING ELSE
 
                .anyRequest()
                .authenticated()
            )

            // JWT FILTER
            .addFilterBefore(
                jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }
}