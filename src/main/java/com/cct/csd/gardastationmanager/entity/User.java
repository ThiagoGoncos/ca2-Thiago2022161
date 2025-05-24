package com.cct.csd.gardastationmanager.entity;

import jakarta.persistence.*;
import java.util.Set;

@Entity  // This class is a JPA entity mapped to a table in the database
public class User {

    @Id  // Primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Auto-increment ID
    private Long id;

    private String name;     // Username used to login
    private String password; // Encrypted password

    // Many-to-Many relationship with Role table
    @ManyToMany(fetch = FetchType.EAGER)  // Always fetch roles with user
    @JoinTable(  // Join table for the relationship
        name = "user_roles",  // Name of the join table
        joinColumns = @JoinColumn(name = "user_id"),  // Foreign key to this class
        inverseJoinColumns = @JoinColumn(name = "role_id")  // Foreign key to Role
    )
    private Set<Role> roles;  // A user can have multiple roles

    public User() {}  // Empty constructor required by JPA

    // Getters and Setters (used to access and modify values)

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Set<Role> getRoles() {
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }
}