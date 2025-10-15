package com.crio.securitydemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.crio.securitydemo.dto.ApiResponse;
import com.crio.securitydemo.dto.RegisterRequest;
import com.crio.securitydemo.entity.User;
import com.crio.securitydemo.service.UserCustomService;

@RestController
@RequestMapping("api/auth")
public class AuthController {

    @Autowired
    private UserCustomService userCustomService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> registerUser(@Validated @RequestBody RegisterRequest registerRequest ){
        User user = new User();
        user.setEmail(registerRequest.getEmail());
        user.setPassword(registerRequest.getPassword());
        user.setFirstName(registerRequest.getFirstName());
        user.setLastName(registerRequest.getLastName());
        User userResponse = userCustomService.registerUser(user);
        return ResponseEntity.ok(new ApiResponse(true, "User registered successfully", userResponse));
    }

    
}
