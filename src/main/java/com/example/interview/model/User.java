package com.example.interview.model;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "app_user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String preferredUsageTimeSlot;

    @ManyToMany
    @JoinTable(
            name = "user_appliance",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "appliance_id")
    )
    private Set<HomeAppliance> appliances = new HashSet<>();

    // Getters and setters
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

    public Set<HomeAppliance> getAppliances() {
        return appliances;
    }

    public void setAppliances(Set<HomeAppliance> appliances) {
        this.appliances = appliances;
    }

    public String getPreferredUsageTimeSlot() {
        return preferredUsageTimeSlot;
    }

    public void setPreferredUsageTimeSlot(String preferredUsageTimeSlot) {
        this.preferredUsageTimeSlot = preferredUsageTimeSlot;
    }
}
