package com.example.spring_ap.repository;

import com.example.spring_ap.entities.Plan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlanRepositorio extends JpaRepository<Plan, Long> {
}
