package com.example.interview.dto;

import java.util.Set;

public class UserDto extends CreateUserDto {
    private Long id;
    private Set<Long> applianceIds;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Set<Long> getApplianceIds() {
        return applianceIds;
    }

    public void setApplianceIds(Set<Long> applianceIds) {
        this.applianceIds = applianceIds;
    }
}
