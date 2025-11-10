package com.example.Xpend.service;

import org.springframework.stereotype.Service;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.Xpend.dto.LoginRequest;
import com.example.Xpend.dto.RegisterRequest;
import com.example.Xpend.model.User;
import com.example.Xpend.repository.UserRepo;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public void register(RegisterRequest request) {
        // Create new user
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        // Encrypt the password
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        // Default role for every user
        user.setRoles("ROLE_USER");

        // Save user in the database
        userRepo.save(user);

        System.out.println("✅ User registered successfully: " + user.getUsername());
    }
    // ✅ Login user (session-based)
    public String login(LoginRequest request, HttpServletRequest httpRequest) {
        // 1️⃣ Authenticate credentials
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));

        // 2️⃣ If successful, create session and store authentication
        HttpSession session = httpRequest.getSession(true); // create session if not exists
        session.setAttribute("SPRING_SECURITY_CONTEXT", authentication);

        System.out.println("✅ User logged in successfully: " + request.getUsername());
        return "User logged in successfully";
    }

    // ✅ Logout user (invalidate session)
    public String logout(HttpServletRequest httpRequest) {
        HttpSession session = httpRequest.getSession(false); // get session if exists
        if (session != null) {
            session.invalidate();
            System.out.println("✅ User logged out successfully");
            return "User logged out successfully";
        }
        return "No active session found";
    }

}
