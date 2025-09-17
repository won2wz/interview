package com.example.interview.controller;

import com.example.interview.model.HomeAppliance;
import com.example.interview.repository.HomeApplianceRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class HomeApplianceControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private HomeApplianceRepository applianceRepository;

    @Test
    void testCreateAndGetAppliance() throws Exception {
        String applianceJson = "{\"name\":\"Fridge\"}";
        mockMvc.perform(post("/api/v1/appliances")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(applianceJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Fridge"));

        HomeAppliance appliance = applianceRepository.findAll().get(0);
        mockMvc.perform(get("/api/v1/appliances/" + appliance.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Fridge"));
    }

    @Test
    void testDeleteAppliance() throws Exception {
        HomeAppliance appliance = new HomeAppliance();
        appliance.setName("TV");
        appliance = applianceRepository.save(appliance);
        mockMvc.perform(delete("/api/v1/appliances/" + appliance.getId()))
                .andExpect(status().isNoContent());
    }
}
