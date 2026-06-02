package com.example.equipment_tracking_system.controller;

import jakarta.validation.Valid;
import com.example.equipment_tracking_system.dto.EquipmentRequest;
import com.example.equipment_tracking_system.entity.Equipment;
import com.example.equipment_tracking_system.service.EquipmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/equipments")
public class EquipmentController {

    private final EquipmentService equipmentService;

    public EquipmentController(EquipmentService equipmentService) {
        this.equipmentService = equipmentService;
    }

    @GetMapping
    public List<Equipment> getAllEquipments() {
        return equipmentService.getAllEquipments();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Equipment> getEquipmentById(@PathVariable Long id) {
        return equipmentService.getEquipmentById(id)
                .map(equipment -> ResponseEntity.ok(equipment))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Equipment> createEquipment(@Valid @RequestBody EquipmentRequest equipmentRequest) {
        Equipment createdEquipment = equipmentService.createEquipment(equipmentRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdEquipment);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Equipment> updateEquipment(
            @PathVariable Long id,
            @Valid @RequestBody EquipmentRequest equipmentRequest
    ) {
        Equipment updatedEquipment = equipmentService.updateEquipment(id, equipmentRequest);

        if (updatedEquipment != null) {
            return ResponseEntity.ok(updatedEquipment);
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEquipment(@PathVariable Long id) {
        boolean deleted = equipmentService.deleteEquipment(id);

        if (deleted) {
            return ResponseEntity.ok("Ekipman silindi.");
        }

        return ResponseEntity.notFound().build();
    }

    @GetMapping("/active/{active}")
    public List<Equipment> getEquipmentsByActiveStatus(@PathVariable boolean active) {
        return equipmentService.getEquipmentsByActiveStatus(active);
    }

    @GetMapping("/search")
    public List<Equipment> searchEquipmentsByName(@RequestParam String name) {
        return equipmentService.searchEquipmentsByName(name);
    }

    @GetMapping("/filter")
    public List<Equipment> filterEquipments(
            @RequestParam String name,
            @RequestParam boolean active
    ) {
        return equipmentService.filterEquipmentsByNameAndActive(name, active);
    }

    @GetMapping("/count")
    public long countEquipmentsByActiveStatus(@RequestParam boolean active) {
        return equipmentService.countEquipmentsByActiveStatus(active);
    }

    @GetMapping("/exists")
    public boolean existsEquipmentByName(@RequestParam String name) {
        return equipmentService.existsEquipmentByName(name);
    }

    @GetMapping("/latest")
    public List<Equipment> getLatestFiveEquipments() {
        return equipmentService.getLatestFiveEquipments();
    }

    @PostMapping("/rollback-test")
    public ResponseEntity<Equipment> createEquipmentWithRollbackTest(@Valid @RequestBody EquipmentRequest equipmentRequest) {
        Equipment createdEquipment = equipmentService.createEquipmentWithRollbackTest(equipmentRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdEquipment);
    }
}