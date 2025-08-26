package com.example.interview.controller;

import com.example.interview.dto.HomeApplianceDto;
import com.example.interview.dto.CreateHomeApplianceDto;
import com.example.interview.model.HomeAppliance;
import com.example.interview.model.User;
import com.example.interview.service.HomeApplianceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/appliances")
public class HomeApplianceController {
    private final HomeApplianceService applianceService;

    public HomeApplianceController(HomeApplianceService applianceService) {
        this.applianceService = applianceService;
    }

    @GetMapping
    public List<HomeApplianceDto> getAllAppliances() {
        return applianceService.getAllAppliances().stream().map(this::toDto).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<HomeApplianceDto> getAppliance(@PathVariable Long id) {
        return applianceService.getAppliance(id)
                .map(this::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public HomeApplianceDto createAppliance(@RequestBody CreateHomeApplianceDto dto) {
        HomeAppliance appliance = new HomeAppliance();
        appliance.setName(dto.getName());
        appliance.setEnergyConsumptionPerHour(dto.getEnergyConsumptionPerHour());
        appliance.setAverageHoursPerDay(dto.getAverageHoursPerDay());
        return toDto(applianceService.saveApplianceWithUsers(appliance, dto.getUserIds()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAppliance(@PathVariable Long id) {
        applianceService.deleteAppliance(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/users")
    public List<Long> getApplianceUsers(@PathVariable Long id) {
        return applianceService.getApplianceUsers(id).stream().map(User::getId).collect(Collectors.toList());
    }

    private HomeApplianceDto toDto(HomeAppliance appliance) {
        HomeApplianceDto dto = new HomeApplianceDto();
        dto.setId(appliance.getId());
        dto.setName(appliance.getName());
        dto.setEnergyConsumptionPerHour(appliance.getEnergyConsumptionPerHour());
        dto.setAverageHoursPerDay(appliance.getAverageHoursPerDay());
        Set<Long> userIds = appliance.getUsers().stream().map(User::getId).collect(Collectors.toSet());
        dto.setUserIds(userIds);
        return dto;
    }
}
