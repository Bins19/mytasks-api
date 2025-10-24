package com.projects.mytasks_api.service;

import com.projects.mytasks_api.dto.AuthResponseDto;
import com.projects.mytasks_api.dto.LoginRequestDto;
import com.projects.mytasks_api.dto.RegisterRequestDto;
import com.projects.mytasks_api.entity.User;
import com.projects.mytasks_api.security.CustomUserDetails;
import com.projects.mytasks_api.security.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;

    private final JwtUtils jwtUtils;

    private final PasswordEncoder passwordEncoder;

    private final UserService userService;

    public AuthResponseDto register(RegisterRequestDto registerRequestDto) {
        var user = User
                .builder()
                .firstName(registerRequestDto.firstName())
                .lastName(registerRequestDto.lastName())
                .email(registerRequestDto.email())
                .password(this.passwordEncoder.encode(registerRequestDto.password()))
                .build();
        this.userService.save(user);
        String token = this.jwtUtils.generateToken(new CustomUserDetails(user));
        return new AuthResponseDto(token);
    }

    public AuthResponseDto login(LoginRequestDto loginRequestDto) {
        this.authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.email(), loginRequestDto.password()));
        User user = this.userService.getByEmail(loginRequestDto.email());
        String token = this.jwtUtils.generateToken(new CustomUserDetails(user));
        return new AuthResponseDto(token);
    }

}
