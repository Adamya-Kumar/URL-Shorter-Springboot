package com.codingshuttle.urlShorter.service;

import com.codingshuttle.urlShorter.DTO.RequestSignUpDTO;
import com.codingshuttle.urlShorter.DTO.ResponseLoginDTO;
import com.codingshuttle.urlShorter.DTO.ResponseSignUpDTO;
import com.codingshuttle.urlShorter.entity.Users;
import com.codingshuttle.urlShorter.exceptions.ResourceNotFoundException;
import com.codingshuttle.urlShorter.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username).orElseThrow(()->
                new ResourceNotFoundException("this is found loadUsername"));
    }

    public Users getUserById(Long userId){
        return userRepository.findById(userId).orElseThrow(()->
                new ResourceNotFoundException("User not found while getUserById"));
    }


}
