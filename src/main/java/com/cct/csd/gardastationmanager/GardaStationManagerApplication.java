package com.cct.csd.gardastationmanager;

import com.cct.csd.gardastationmanager.entity.Role;

import com.cct.csd.gardastationmanager.entity.User;
import com.cct.csd.gardastationmanager.repository.RoleRepository;
import com.cct.csd.gardastationmanager.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.cct.csd.gardastationmanager.util.GardaStationCSVImporter;

import java.util.Optional;
import java.util.Set;

@SpringBootApplication
public class GardaStationManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(GardaStationManagerApplication.class, args);
    }

    @Bean
    public CommandLineRunner run(UserRepository userRepo, RoleRepository roleRepo,
                                 PasswordEncoder passwordEncoder,
                                 GardaStationCSVImporter csvImporter) {
        return args -> {
            Role adminRole = roleRepo.findByName("ROLE_ADMIN")
                    .orElseGet(() -> roleRepo.save(new Role("ROLE_ADMIN")));

            Optional<User> existingAdmin = userRepo.findByName("CCT1234");

            if (existingAdmin.isEmpty()) {
                User adminUser = new User();
                adminUser.setName("CCT1234");
                adminUser.setPassword(passwordEncoder.encode("54321"));
                adminUser.setRoles(Set.of(adminRole));
                userRepo.save(adminUser);
                System.out.println("✅ Admin user CCT1234 has been successfully created!");
            } else {
                System.out.println("ℹ️ Admin user CCT1234 already exists.");
            }

            csvImporter.importCSVDataIfEmpty();
        };
    }
}