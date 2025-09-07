package com.examen.es.hospital_crud.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examen.es.hospital_crud.dto.request.PacienteRequestDTO;
import com.examen.es.hospital_crud.dto.response.PacienteResponseDTO;
import com.examen.es.hospital_crud.service.Impl.PacienteServiceImpl;

@RestController
@RequestMapping("/api/v1/pacientes)")
public class PacienteController {
    private final PacienteServiceImpl pacienteService;

    public PacienteController(PacienteServiceImpl pacienteService) {
        this.pacienteService = pacienteService;
    }

    @GetMapping("/new")
    public ResponseEntity<PacienteResponseDTO> saveNewPaciente(@RequestBody PacienteRequestDTO pacienteDTO) {
        PacienteResponseDTO saved = pacienteService.saveNewPaciente(pacienteDTO);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/paciente")
    public ResponseEntity<PacienteResponseDTO> findByName(@RequestParam String name) {
        return pacienteService.getPacienteByName(name).map(
            ResponseEntity::ok
        ).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/paciente")
    public ResponseEntity<PacienteResponseDTO> updatePaciente(@RequestBody PacienteRequestDTO pacienteDTO) {
        return pacienteService.updatePaciente(pacienteDTO).map(
            ResponseEntity::ok
        ).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
