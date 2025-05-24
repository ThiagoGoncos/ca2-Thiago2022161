package com.cct.csd.gardastationmanager.service;

import com.cct.csd.gardastationmanager.entity.User;
import com.cct.csd.gardastationmanager.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service // Marks this class as a Spring service component
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    // This method is used by Spring Security to load user details by username (here: name)
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Looks for a user in the DB by name
        User user = userRepository.findByName(username)
            // Throws error if user not found
            .orElseThrow(() -> new UsernameNotFoundException("User not found with name: " + username));

        // Converts our User entity into a Spring Security User object
        return new org.springframework.security.core.userdetails.User(
            user.getName(), // username
            user.getPassword(), // encrypted password
            // Convert each role to a "SimpleGrantedAuthority" (used by Spring for auth)
            user.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority(role.getName()))
                .collect(Collectors.toList())
        );
    }
    
}