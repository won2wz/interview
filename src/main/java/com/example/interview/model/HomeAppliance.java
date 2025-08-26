package com.example.interview.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class HomeAppliance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Double energyConsumptionPerHour; // in kWh
    private Double averageHoursPerDay; // hours per day when appliance is on

    @ManyToMany(mappedBy = "appliances")
    private Set<User> users = new HashSet<>();

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Double getEnergyConsumptionPerHour() { return energyConsumptionPerHour; }
    public void setEnergyConsumptionPerHour(Double energyConsumptionPerHour) { this.energyConsumptionPerHour = energyConsumptionPerHour; }
    public Double getAverageHoursPerDay() { return averageHoursPerDay; }
    public void setAverageHoursPerDay(Double averageHoursPerDay) { this.averageHoursPerDay = averageHoursPerDay; }
    public Set<User> getUsers() { return users; }
}
