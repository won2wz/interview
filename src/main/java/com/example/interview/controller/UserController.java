package com.example.interview.controller;

import com.example.interview.dto.CreateUserDto;
import com.example.interview.dto.UserDto;
import com.example.interview.model.HomeAppliance;
import com.example.interview.model.User;
import com.example.interview.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserDto> getAllUsers() {
        return userService.getAllUsers().stream().map(this::toDto).collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUser(@PathVariable Long id) {
        return userService.getUser(id)
                .map(this::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public UserDto createUser(@RequestBody CreateUserDto dto) {
        User user = new User();
        user.setName(dto.getName());
        return toDto(userService.saveUserWithAppliances(user, dto.getApplianceIds()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUser(@PathVariable Long id, @RequestBody CreateUserDto dto) {
        return userService.getUser(id).map(user -> {
            user.setName(dto.getName());
            User updatedUser = userService.saveUserWithAppliances(user, dto.getApplianceIds());
            return ResponseEntity.ok(toDto(updatedUser));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/appliances")
    public List<Long> getUserAppliances(@PathVariable Long id) {
        return userService.getUserAppliances(id).stream().map(HomeAppliance::getId).collect(Collectors.toList());
    }

    @PostMapping("/{userId}/appliances/{applianceId}")
    public ResponseEntity<Void> pairAppliance(@PathVariable Long userId, @PathVariable Long applianceId) {
        if (userService.pairAppliance(userId, applianceId)) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{userId}/appliances/{applianceId}")
    public ResponseEntity<Void> unpairAppliance(@PathVariable Long userId, @PathVariable Long applianceId) {
        if (userService.unpairAppliance(userId, applianceId)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    private UserDto toDto(User user) {
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        Set<Long> applianceIds = user.getAppliances().stream().map(HomeAppliance::getId).collect(Collectors.toSet());
        dto.setApplianceIds(applianceIds);
        return dto;
    }
}
