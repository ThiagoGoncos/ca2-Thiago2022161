package com.cct.csd.gardastationmanager.service;

import com.cct.csd.gardastationmanager.dto.UserDto;
import com.cct.csd.gardastationmanager.entity.User;

public interface UserService {
    void saveUser(UserDto userDto);
    User findByEmail(String email);
}
