package com.billgeneration.bill_generation.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "roles", schema = "billing")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "role_id")
    private Integer roleId;

    @Column(length = 50)
    private String name;

    // Constructors, Getters, and Setters
    public Role() {}

    public Role(String name) {
        this.name = name;
    }

    public Integer getRoleId() { return roleId; }
    public void setRoleId(Integer roleId) { this.roleId = roleId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
