package com.cct.csd.gardastationmanager.repository;

import com.cct.csd.gardastationmanager.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByEmail(String email);
}