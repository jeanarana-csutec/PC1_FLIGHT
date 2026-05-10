package com.example.pc1.Auth;


import com.example.pc1.Exceptions.UserException;
import com.example.pc1.User.domain.User;
import com.example.pc1.User.infrastructure.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DTOLoginResponse login(DTO_LoginRequest dto) {

        User user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new UserException("Usuario no existe."));

        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())) {
            throw new UserException("Password Incorrecta");
        }

        String token = jwtService.generateToken(user.getEmail(), user.getRole());

        return new DTOLoginResponse(token);
    }
}
