package com.example.interview.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
public class HomeAppliance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    private LocalDateTime lastUsedTimestamp;
    private Integer usageFrequency;

    @Enumerated(EnumType.STRING)
    private OperationalStatus operationalStatus;

    @ManyToMany(mappedBy = "appliances")
    private Set<User> users = new HashSet<>();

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

    public Set<User> getUsers() {
        return users;
    }

    public LocalDateTime getLastUsedTimestamp() {
        return lastUsedTimestamp;
    }

    public void setLastUsedTimestamp(LocalDateTime lastUsedTimestamp) {
        this.lastUsedTimestamp = lastUsedTimestamp;
    }

    public Integer getUsageFrequency() {
        return usageFrequency;
    }

    public void setUsageFrequency(Integer usageFrequency) {
        this.usageFrequency = usageFrequency;
    }

    public OperationalStatus getOperationalStatus() {
        return operationalStatus;
    }

    public void setOperationalStatus(OperationalStatus operationalStatus) {
        this.operationalStatus = operationalStatus;
    }
}
