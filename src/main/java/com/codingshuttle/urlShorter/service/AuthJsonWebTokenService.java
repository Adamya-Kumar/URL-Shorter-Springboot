package com.codingshuttle.urlShorter.service;

import com.codingshuttle.urlShorter.DTO.RequestSignUpDTO;
import com.codingshuttle.urlShorter.DTO.ResponseLoginDTO;
import com.codingshuttle.urlShorter.entity.Users;
import com.codingshuttle.urlShorter.exceptions.ResourceNotFoundException;
import com.codingshuttle.urlShorter.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import java.util.Optional;


@Service
@RequiredArgsConstructor
public class AuthJsonWebTokenService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JsonToken jsonToken;




    public boolean signup(RequestSignUpDTO signup){
        Optional<Users> user=userRepository.findByUsername(signup.getUsername());
        if(user.isPresent()){
            throw  new ResourceNotFoundException("User not found");
        }
        Users createNewUser=modelMapper.map(signup, Users.class);
        createNewUser.setPassword(passwordEncoder.encode(createNewUser.getPassword()));
        Optional<Users> savedUser = Optional.of(userRepository.save(createNewUser));
        return true;
    }

    public ResponseLoginDTO login(RequestSignUpDTO login) {
        Authentication authentication=authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(login.getUsername(),login.getPassword()));
        Users user=(Users) authentication.getPrincipal();
        String token = jsonToken.generateToken(user);
        return new ResponseLoginDTO(user.getId(),user.getUsername(),token);
    }
}
