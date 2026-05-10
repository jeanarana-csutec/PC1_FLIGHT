package com.example.pc1.User.aplication;

import com.example.pc1.DTOUser_CreateRequest.DTOUser_CreateRequest;
import com.example.pc1.DTOUser_CreateResponse.DTOUser_CreateResponse;
import com.example.pc1.User.domain.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService uservice;
    @PostMapping("/register")
    public ResponseEntity<DTOUser_CreateResponse> createUser(@Valid @RequestBody DTOUser_CreateRequest D_R){
        return new ResponseEntity<>(uservice.createUser(D_R), HttpStatus.CREATED);
    }
}
