package com.example.interview.service;

import com.example.interview.model.HomeAppliance;
import com.example.interview.model.User;
import com.example.interview.repository.HomeApplianceRepository;
import com.example.interview.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class HomeApplianceService {
    private final HomeApplianceRepository applianceRepository;
    private final UserRepository userRepository;

    public HomeApplianceService(HomeApplianceRepository applianceRepository, UserRepository userRepository) {
        this.applianceRepository = applianceRepository;
        this.userRepository = userRepository;
    }

    public List<HomeAppliance> getAllAppliances() {
        return applianceRepository.findAll();
    }

    public Optional<HomeAppliance> getAppliance(Long id) {
        return applianceRepository.findById(id);
    }

    public HomeAppliance saveAppliance(HomeAppliance appliance) {
        return applianceRepository.save(appliance);
    }

    public HomeAppliance saveApplianceWithUsers(HomeAppliance appliance, Set<Long> userIds) {
        if (userIds != null && !userIds.isEmpty()) {
            List<User> users = userRepository.findAllById(userIds);
            appliance.getUsers().clear();
            appliance.getUsers().addAll(users);
            // Update the reverse relationship
            for (User user : users) {
                user.getAppliances().add(appliance);
            }
        }
        return applianceRepository.save(appliance);
    }

    public void deleteAppliance(Long id) {
        applianceRepository.deleteById(id);
    }

    public List<User> getApplianceUsers(Long applianceId) {
        return applianceRepository.findById(applianceId)
                .map(HomeAppliance::getUsers)
                .map(List::copyOf)
                .orElse(List.of());
    }
}
