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
public class UserService {
    private final UserRepository userRepository;
    private final HomeApplianceRepository applianceRepository;

    public UserService(UserRepository userRepository, HomeApplianceRepository applianceRepository) {
        this.userRepository = userRepository;
        this.applianceRepository = applianceRepository;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUser(Long id) {
        return userRepository.findById(id);
    }

    public User saveUser(User user) {
        return userRepository.save(user);
    }

    public User saveUserWithAppliances(User user, Set<Long> applianceIds) {
        if (applianceIds != null && !applianceIds.isEmpty()) {
            List<HomeAppliance> appliances = applianceRepository.findAllById(applianceIds);
            user.getAppliances().clear();
            user.getAppliances().addAll(appliances);
            // Update the reverse relationship
            for (HomeAppliance appliance : appliances) {
                appliance.getUsers().add(user);
            }
        }
        return userRepository.save(user);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    public List<HomeAppliance> getUserAppliances(Long userId) {
        return userRepository.findById(userId)
                .map(User::getAppliances)
                .map(List::copyOf)
                .orElse(List.of());
    }

    public boolean pairAppliance(Long userId, Long applianceId) {
        Optional<User> userOpt = userRepository.findById(userId);
        Optional<HomeAppliance> applianceOpt = applianceRepository.findById(applianceId);
        if (userOpt.isPresent() && applianceOpt.isPresent()) {
            User user = userOpt.get();
            HomeAppliance appliance = applianceOpt.get();
            user.getAppliances().add(appliance);
            appliance.getUsers().add(user);
            userRepository.save(user);
            applianceRepository.save(appliance);
            return true;
        }
        return false;
    }

    public boolean unpairAppliance(Long userId, Long applianceId) {
        Optional<User> userOpt = userRepository.findById(userId);
        Optional<HomeAppliance> applianceOpt = applianceRepository.findById(applianceId);
        if (userOpt.isPresent() && applianceOpt.isPresent()) {
            User user = userOpt.get();
            HomeAppliance appliance = applianceOpt.get();
            user.getAppliances().remove(appliance);
            appliance.getUsers().remove(user);
            userRepository.save(user);
            applianceRepository.save(appliance);
            return true;
        }
        return false;
    }
}
