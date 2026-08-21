package com.Task_Management.Service;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.Task_Management.DTO.AuthResponseDTO;
import com.Task_Management.DTO.ForgotPasswordDTO;
import com.Task_Management.DTO.LoginRequestDTO;
import com.Task_Management.DTO.RegisterRequestDTO;
import com.Task_Management.DTO.ResetPasswordDTO;
import com.Task_Management.Entity.UserAuth;
import com.Task_Management.Exception.BadRequestException;
import com.Task_Management.Exception.ConflictException;
import com.Task_Management.Exception.ResourceNotFoundException;
import com.Task_Management.Repository.UserAuthRepository;
import com.Task_Management.Security.EmailService;
import com.Task_Management.Security.JWTUtil;
import com.Task_Management.Security.TokenKillingService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserAuthService {

    @Autowired
    private UserAuthRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JWTUtil jwtUtil;

    @Autowired
    private EmailService emailService;

    @Autowired
    private TokenKillingService tokenBlock;



    public AuthResponseDTO register(
            RegisterRequestDTO register) {

        Optional<UserAuth> existingUser =
                userRepo.findByUserOfficialEmail(
                        register.userOfficialEmail);

        if (existingUser.isPresent()) {

            throw new ConflictException(
                    "User already exists with email: "
                    + register.userOfficialEmail);
        }


        UserAuth user =
                new UserAuth();


        user.setUserName(
                register.userName);

        user.setUserOfficialEmail(
                register.userOfficialEmail);

        user.setPassword(
                passwordEncoder.encode(
                        register.password));

        user.setRole(
                register.role);


        userRepo.save(user);


        String token =
                jwtUtil.generateToken(user);


        return new AuthResponseDTO(
                token,
                "User register successfully");
    }


    public String login(
            LoginRequestDTO login) {

        UserAuth user =
                userRepo
                .findByUserOfficialEmail(
                        login.userOfficialEmail)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"));


        if (!passwordEncoder.matches(
                login.password,
                user.getPassword())) {

            throw new BadRequestException(
                    "Invalid credentials");
        }


        return jwtUtil.generateToken(user);
    }

    public void forgotPassword(
            ForgotPasswordDTO forgotPassword) {

        UserAuth user =
                userRepo
                .findByUserOfficialEmail(
                        forgotPassword.email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found"));


        String token =
                UUID.randomUUID().toString();


        user.setResetToken(token);


        user.setResetTokenExpire(
                new Date(
                        System.currentTimeMillis()
                        + 10 * 60 * 1000
                )
        );


        userRepo.save(user);


        emailService.sendResetPasswordMail(
                forgotPassword.email,
                token
        );
    }

    public void resetPassword(
            ResetPasswordDTO resetPassword) {

        UserAuth user =
                userRepo
                .findByResetToken(
                        resetPassword.token)
                .orElseThrow(() ->
                        new BadRequestException(
                                "Invalid reset token"));


        if (user.getResetTokenExpire() == null ||
            user.getResetTokenExpire()
                .before(new Date())) {

            throw new BadRequestException(
                    "Reset token has expired");
        }


        if (resetPassword.newPassword == null ||
            resetPassword.newPassword
                    .trim()
                    .isEmpty()) {

            throw new BadRequestException(
                    "New password cannot be empty");
        }


        user.setPassword(
                passwordEncoder.encode(
                        resetPassword.newPassword)
        );


        user.setResetToken(null);

        user.setResetTokenExpire(null);


        userRepo.save(user);
    }


    public String loggedOut(
            HttpServletRequest request) {

        String header =
                request.getHeader(
                        "Authorization");


        String token =
                jwtUtil.extractToken(header);


        if (token != null) {

            tokenBlock.isBlockToken(token);
        }


        return "Logged out successfully";
    }
}