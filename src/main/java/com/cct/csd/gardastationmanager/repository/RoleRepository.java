package com.cct.csd.gardastationmanager.repository;

import com.cct.csd.gardastationmanager.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    // Inherits basic CRUD operations from JpaRepository for the Role entity

    Optional<Role> findByName(String name);
    // Custom method to find a Role by its name (returns Optional to handle null safely)
}