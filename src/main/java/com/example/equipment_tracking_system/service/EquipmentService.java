package com.example.equipment_tracking_system.service;

import com.example.equipment_tracking_system.dto.EquipmentRequest;
import com.example.equipment_tracking_system.entity.Equipment;
import com.example.equipment_tracking_system.repository.EquipmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class EquipmentService {

    private final EquipmentRepository equipmentRepository;

    public EquipmentService(EquipmentRepository equipmentRepository) {
        this.equipmentRepository = equipmentRepository;
    }

    public List<Equipment> getAllEquipments() {
        return equipmentRepository.findAll();
    }

    public Optional<Equipment> getEquipmentById(Long id) {
        return equipmentRepository.findById(id);
    }

    @Transactional
    public Equipment createEquipment(EquipmentRequest equipmentRequest) {
        Equipment equipment = new Equipment();

        equipment.setName(equipmentRequest.getName());
        equipment.setDescription(equipmentRequest.getDescription());

        if (equipmentRequest.getActive() != null) {
            equipment.setActive(equipmentRequest.getActive());
        } else {
            equipment.setActive(false);
        }

        return equipmentRepository.save(equipment);
    }

    @Transactional
    public Equipment updateEquipment(Long id, EquipmentRequest equipmentRequest) {
        Optional<Equipment> optionalEquipment = equipmentRepository.findById(id);

        if (optionalEquipment.isPresent()) {
            Equipment existingEquipment = optionalEquipment.get();

            existingEquipment.setName(equipmentRequest.getName());
            existingEquipment.setDescription(equipmentRequest.getDescription());

            if (equipmentRequest.getActive() != null) {
                existingEquipment.setActive(equipmentRequest.getActive());
            }

            return equipmentRepository.save(existingEquipment);
        }

        return null;
    }

    @Transactional
    public boolean deleteEquipment(Long id) {
        Optional<Equipment> optionalEquipment = equipmentRepository.findById(id);

        if (optionalEquipment.isPresent()) {
            equipmentRepository.deleteById(id);
            return true;
        }

        return false;
    }

    public List<Equipment> getEquipmentsByActiveStatus(boolean active) {
        return equipmentRepository.findByActive(active);
    }

    public List<Equipment> searchEquipmentsByName(String name) {
        return equipmentRepository.findByNameContainingIgnoreCase(name);
    }

    public List<Equipment> filterEquipmentsByNameAndActive(String name, boolean active) {
        return equipmentRepository.findByNameContainingIgnoreCaseAndActive(name, active);
    }

    public long countEquipmentsByActiveStatus(boolean active) {
        return equipmentRepository.countByActive(active);
    }

    public boolean existsEquipmentByName(String name) {
        return equipmentRepository.existsByNameIgnoreCase(name);
    }

    public List<Equipment> getLatestFiveEquipments() {
        return equipmentRepository.findTop5ByOrderByIdDesc();
    }

    @Transactional
    public Equipment createEquipmentWithRollbackTest(EquipmentRequest equipmentRequest) {
        Equipment equipment = new Equipment();

        equipment.setName(equipmentRequest.getName());
        equipment.setDescription(equipmentRequest.getDescription());

        if (equipmentRequest.getActive() != null) {
            equipment.setActive(equipmentRequest.getActive());
        } else {
            equipment.setActive(false);
        }

        Equipment savedEquipment = equipmentRepository.save(equipment);

        if (true) {
            throw new RuntimeException("Rollback testi için bilinçli hata oluşturuldu.");
        }

        return savedEquipment;
    }
}