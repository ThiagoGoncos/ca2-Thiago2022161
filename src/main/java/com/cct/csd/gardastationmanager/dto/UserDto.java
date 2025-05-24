package com.cct.csd.gardastationmanager.dto;

// DTO = Data Transfer Object. Used to transfer only necessary data (not the full User entity)
public class UserDto {
    private String name; // username for login
    private String password; // plain text password (will be encrypted later)

    public UserDto() {} // empty constructor

    public UserDto(String name, String password) {
        this.name = name;
        this.password = password;
    }

    // getter and setter for name (username)
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    // getter and setter for password
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
}