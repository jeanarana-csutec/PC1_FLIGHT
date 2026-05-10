package com.example.pc1.User.domain;

import com.example.pc1.DTOUser_CreateRequest.DTOUser_CreateRequest;
import com.example.pc1.DTOUser_CreateResponse.DTOUser_CreateResponse;
import com.example.pc1.Exceptions.UserException;
import com.example.pc1.User.infrastructure.UserRepository;
import org.modelmapper.ModelMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final ModelMapper modelMapper;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DTOUser_CreateResponse createUser(DTOUser_CreateRequest dto) {

        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new UserException("Ya existe el usuario");
        }

        User user = modelMapper.map(dto, User.class);

        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        user.setRole(Role.USER);

        user = userRepository.save(user);

        return modelMapper.map(user, DTOUser_CreateResponse.class);
    }
}