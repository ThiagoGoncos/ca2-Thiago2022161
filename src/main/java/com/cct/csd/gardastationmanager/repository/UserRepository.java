package com.cct.csd.gardastationmanager.repository;

import com.cct.csd.gardastationmanager.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // This interface gives us all basic CRUD methods for User entity

    Optional<User> findByName(String name);
    // Custom query to find a user by their name (used for login and validation)
    // Optional is used to safely handle cases where user is not found
}