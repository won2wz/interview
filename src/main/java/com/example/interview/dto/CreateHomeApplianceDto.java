package com.example.interview.dto;

import java.util.Set;

public class CreateHomeApplianceDto {
    private String name;
    private Double energyConsumptionPerHour; // in kWh
    private Double averageHoursPerDay; // hours per day when appliance is on
    private Set<Long> userIds;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Double getEnergyConsumptionPerHour() { return energyConsumptionPerHour; }
    public void setEnergyConsumptionPerHour(Double energyConsumptionPerHour) { this.energyConsumptionPerHour = energyConsumptionPerHour; }
    public Double getAverageHoursPerDay() { return averageHoursPerDay; }
    public void setAverageHoursPerDay(Double averageHoursPerDay) { this.averageHoursPerDay = averageHoursPerDay; }
    public Set<Long> getUserIds() { return userIds; }
    public void setUserIds(Set<Long> userIds) { this.userIds = userIds; }
}
