package com.cct.csd.gardastationmanager.entity;

import jakarta.persistence.*;
import java.util.Set;

@Entity  // This class will be mapped to a database table automatically
public class Role {

    @Id  // Primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Auto-increment
    private Long id;

    @Column(unique = true)  // Role name must be unique (no duplicates)
    private String name;

    @ManyToMany(mappedBy = "roles")  // This matches the relationship declared in User
    private Set<User> users;  // A role can belong to many users

    public Role() {}  // Empty constructor required by JPA

    public Role(String name) {  // Constructor to quickly create a role by name
        this.name = name;
    }

    // Getters and Setters (used by JPA and also for accessing/modifying data)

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

    public Set<User> getUsers() {
        return users;
    }

    public void setUsers(Set<User> users) {
        this.users = users;
    }
}