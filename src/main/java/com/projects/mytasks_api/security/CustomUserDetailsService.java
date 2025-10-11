package com.projects.mytasks_api.security;

import com.projects.mytasks_api.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return this.userRepository
                   .findByEmail(username.toLowerCase()).map(CustomUserDetails::new)
                   .orElseThrow(() ->
                       new UsernameNotFoundException(String.format("User with email: %s not found", username)));
    }

}
