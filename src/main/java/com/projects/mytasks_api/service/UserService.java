package com.projects.mytasks_api.service;

import com.projects.mytasks_api.entity.User;
import com.projects.mytasks_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User getByEmail(String username) {
        return this.userRepository.findByEmail(username.toLowerCase()).orElseThrow(() ->
                new UsernameNotFoundException(String.format("User with email: %s not found", username)));
    }

    public User save(User user) {
        return this.userRepository.save(user);
    }

}
