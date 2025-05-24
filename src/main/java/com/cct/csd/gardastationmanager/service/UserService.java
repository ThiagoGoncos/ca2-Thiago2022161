package com.cct.csd.gardastationmanager.service;

import com.cct.csd.gardastationmanager.dto.UserDto;
import com.cct.csd.gardastationmanager.entity.User;

import java.util.Optional;

public interface UserService {

    // Saves a new user using data from the DTO (used during registration)
    void saveUser(UserDto userDto);

    // Finds a user by username (used for login or validation)
    Optional<User> findByUsername(String username); 
}