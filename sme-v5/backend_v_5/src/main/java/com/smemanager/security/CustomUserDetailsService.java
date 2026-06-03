package com.smemanager.security;

import com.smemanager.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Standalone UserDetailsService.
 *
 * Moving this out of SecurityConfig into its own @Service breaks the
 * circular dependency:
 *   SecurityConfig  → injects JwtAuthFilter
 *   JwtAuthFilter   → injects UserDetailsService
 *   UserDetailsService was a @Bean inside SecurityConfig  ← cycle!
 *
 * Now JwtAuthFilter injects CustomUserDetailsService directly,
 * which has no dependency on SecurityConfig at all.
 */
@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));
    }
}
