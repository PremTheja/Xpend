package com.example.Xpend.security;

import com.example.Xpend.model.User;          // <-- import your User model
import com.example.Xpend.repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepo userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // findByUsername returns Optional<User> (as in your repo)
        User user = userRepository.findByUsername(username)
                   .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        // If roles is a comma-separated string like "ROLE_USER,ROLE_ADMIN", split it.
        String[] roles = user.getRoles() != null ? user.getRoles().split("\\s*,\\s*") : new String[0];

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .authorities(roles)   // accepts String... authorities
                .accountExpired(false)
                .accountLocked(false)
                .credentialsExpired(false)
                .disabled(false)
                .build();
    }
}

