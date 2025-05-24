package com.cct.csd.gardastationmanager.service;

import com.cct.csd.gardastationmanager.dto.UserDto;
import com.cct.csd.gardastationmanager.entity.Role;
import com.cct.csd.gardastationmanager.entity.User;
import com.cct.csd.gardastationmanager.repository.RoleRepository;
import com.cct.csd.gardastationmanager.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Set;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository; // to save and find users

    @Autowired
    private RoleRepository roleRepository; // to check or create roles

    @Autowired
    private PasswordEncoder passwordEncoder; // to encrypt user password

    @Override
    public void saveUser(UserDto userDto) {
        User user = new User();
        user.setName(userDto.getName());
        user.setPassword(passwordEncoder.encode(userDto.getPassword())); // encrypt password

        // check if "ROLE_USER" exists, if not, create it
        Role role = roleRepository.findByName("ROLE_USER")
                .orElseGet(() -> roleRepository.save(new Role("ROLE_USER")));

        user.setRoles(Set.of(role)); // set default role for new user
        userRepository.save(user); // save user to the database
    }
    
    @Override
    public Optional<User> findByUsername(String username) {
        return userRepository.findByName(username); // find user by username
    }
    
}