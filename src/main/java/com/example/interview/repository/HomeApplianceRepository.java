package com.example.interview.repository;

import com.example.interview.model.HomeAppliance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HomeApplianceRepository extends JpaRepository<HomeAppliance, Long> {
}
