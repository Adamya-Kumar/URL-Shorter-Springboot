package com.codingshuttle.urlShorter.controller;

import com.codingshuttle.urlShorter.DTO.RequestSignUpDTO;
import com.codingshuttle.urlShorter.DTO.ResponseLoginDTO;
import com.codingshuttle.urlShorter.service.AuthJsonWebTokenService;
import com.codingshuttle.urlShorter.service.CustomUserDetailsService;
import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthController {
    private final AuthJsonWebTokenService authService;

    @PostMapping("/signup")
    public boolean signup(@RequestBody RequestSignUpDTO sign) {
        return authService.signup(sign);
    }

    @PostMapping("/login")
    public ResponseLoginDTO login(@RequestBody RequestSignUpDTO login){
        return authService.login(login);
    }
}
