package com.example.interview.dto;

import java.util.Set;

public class CreateUserDto {
    private String name;
    private Set<Long> applianceIds;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Long> getApplianceIds() {
        return applianceIds;
    }

    public void setApplianceIds(Set<Long> applianceIds) {
        this.applianceIds = applianceIds;
    }
}
