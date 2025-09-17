package com.example.interview.dto;

import java.util.Set;

public class HomeApplianceDto extends CreateHomeApplianceDto {
    private Long id;
    private Set<Long> userIds;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Set<Long> getUserIds() {
        return userIds;
    }

    public void setUserIds(Set<Long> userIds) {
        this.userIds = userIds;
    }
}
