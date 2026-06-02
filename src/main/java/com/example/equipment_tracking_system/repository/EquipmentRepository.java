package com.example.equipment_tracking_system.repository;

import com.example.equipment_tracking_system.entity.Equipment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EquipmentRepository extends JpaRepository<Equipment, Long> {

    List<Equipment> findByActive(boolean active);

    List<Equipment> findByNameContainingIgnoreCase(String name);

    List<Equipment> findByNameContainingIgnoreCaseAndActive(String name, boolean active);

    long countByActive(boolean active);

    boolean existsByNameIgnoreCase(String name);

    List<Equipment> findTop5ByOrderByIdDesc();
}