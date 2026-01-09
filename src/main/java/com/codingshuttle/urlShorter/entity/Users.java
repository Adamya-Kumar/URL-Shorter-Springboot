package com.codingshuttle.urlShorter.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Entity
@Table(name = "users")
@Data
public class Users implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //@Column(unique = true, nullable = false)
    private String username;

   // @Column(nullable = false)
    private String password;   // store bcrypt hashed

    //@Column(nullable = false)
    private String role;       // e.g. ROLE_USER, ROLE_ADMIN

    @Column(nullable = false)
    private boolean enabled = true; // for account active/inactive


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }

    @Override
    public String getPassword() {
        return this.password;
    }

    @Override
    public String getUsername() {
        return this.username;
    }

}

