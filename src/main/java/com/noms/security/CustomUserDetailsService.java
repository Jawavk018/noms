package com.noms.security;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.noms.entity.User;
import com.noms.repository.UserRepository;

@Service
//@RequiredArgsConstructor  // Lombok generates constructor automatically
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;
    
    // Remove this manual constructor - Lombok already creates it!
     public CustomUserDetailsService(UserRepository userRepository) {
         this.userRepository = userRepository;
     }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        return org.springframework.security.core.userdetails.User.builder()
            .username(user.getUsername())
            .password(user.getPasswordHash())
            .authorities(user.getRole().name())
            .disabled(!Boolean.TRUE.equals(user.getIsActive()))
            .build();
    }
}