package com.cct.csd.gardastationmanager.service;

import com.cct.csd.gardastationmanager.dto.UserDto;
import com.cct.csd.gardastationmanager.entity.User;

import java.util.Optional;

public interface UserService {
    void saveUser(UserDto userDto);
    Optional<User> findByUsername(String username); 
}