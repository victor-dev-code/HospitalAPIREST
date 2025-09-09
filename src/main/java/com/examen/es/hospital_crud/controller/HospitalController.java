package com.examen.es.hospital_crud.controller;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examen.es.hospital_crud.dto.response.ConsultaResponseDTO;
import com.examen.es.hospital_crud.service.Impl.HospitalServiceImpl;

@RestController
@RequestMapping("/api/v1/servicios_hospital")
public class HospitalController {

    private final ModelMapper modelMapper;
    private final HospitalServiceImpl hospitalService;

    public HospitalController(HospitalServiceImpl hospitalService, ModelMapper modelMapper) {
        this.hospitalService = hospitalService;
        this.modelMapper = modelMapper;
    }

    @PostMapping("/asignar_doctor")
    public ResponseEntity<ConsultaResponseDTO> asignarDoctor(@RequestParam Long pacienteId, @RequestParam Long doctorId) {
        ConsultaResponseDTO saved = hospitalService.asignarDoctor(pacienteId, doctorId);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/listado_consultas")
    public ResponseEntity<List<ConsultaResponseDTO>> listarPacientesPorDoctor() {
        return null;
    }
}
