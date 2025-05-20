package com.cct.csd.gardastationmanager.repository;

import com.cct.csd.gardastationmanager.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username); // ou findByEmail se estiver usando email
}
