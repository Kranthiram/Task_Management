package com.Task_Management.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Task_Management.DTO.AuthResponseDTO;
import com.Task_Management.DTO.ForgotPasswordDTO;
import com.Task_Management.DTO.LoginRequestDTO;
import com.Task_Management.DTO.RegisterRequestDTO;
import com.Task_Management.DTO.ResetPasswordDTO;
import com.Task_Management.Service.UserAuthService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/userAuth")
@RequiredArgsConstructor
public class UserAuthController {

    @Autowired
    private UserAuthService userService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponseDTO> register(
            @RequestBody RegisterRequestDTO register) {

        return ResponseEntity.ok(userService.register(register));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(
            @RequestBody LoginRequestDTO login) {

        String token = userService.login(login);

        return ResponseEntity.ok(
                new AuthResponseDTO(token, "Login successful")
        );
    }

    @PostMapping("/forgot_password")
    public ResponseEntity<String> forgotPassword(
            @RequestBody ForgotPasswordDTO forgotPassword) {

        userService.forgotPassword(forgotPassword);

        return ResponseEntity.ok(
                "Reset Password link sent over on your email"
        );
    }

    @PostMapping("/reset_password")
    public ResponseEntity<String> resetPassword(
            @RequestBody ResetPasswordDTO resetPassword) {

        userService.resetPassword(resetPassword);

        return ResponseEntity.ok("Password Reset Successfully");
    }

    @PostMapping("/loggedOut")
    public ResponseEntity<String> loggedOut(
            HttpServletRequest request) {

        return ResponseEntity.ok(userService.loggedOut(request));
    }
}