package com.examen.es.hospital_crud.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examen.es.hospital_crud.dto.request.DoctorRequestDTO;
import com.examen.es.hospital_crud.dto.response.DoctorResponseDTO;
import com.examen.es.hospital_crud.service.Impl.DoctorServiceImpl;

@RestController
@RequestMapping("/api/v1/doctors")
public class DoctorController {
    private final DoctorServiceImpl doctorService;
    
    public DoctorController(DoctorServiceImpl doctorService) {
        this.doctorService = doctorService;
    }

    @PostMapping("/new")
    public ResponseEntity<DoctorResponseDTO> saveNewDoctor(@RequestBody DoctorRequestDTO doctorDTO) {
        DoctorResponseDTO saved = doctorService.saveDoctor(doctorDTO);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DoctorResponseDTO> findById(@PathVariable Long id) {
        return doctorService.getById(id).map(
            ResponseEntity::ok
        ).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<List<DoctorResponseDTO>> getAllDoctors() {
        List<DoctorResponseDTO> doctorDTO = doctorService.getAllDoctors();
        if (doctorDTO.isEmpty()) 
            return ResponseEntity.noContent().build();
        return ResponseEntity.ok(doctorDTO);
    }

    @GetMapping("/doctor")
    public ResponseEntity<DoctorResponseDTO> findByName(@RequestParam String name) {
        return doctorService.getDoctorByName(name).map(
            ResponseEntity::ok
        ).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/doctor")
    public ResponseEntity<DoctorResponseDTO> updateDoctor(@RequestBody DoctorRequestDTO doctorDTO) {
        return doctorService.updateDoctor(doctorDTO).map(
            ResponseEntity::ok
        ).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
