package com.examen.es.hospital_crud.service;

import java.util.Optional;

import com.examen.es.hospital_crud.dto.request.PacienteRequestDTO;
import com.examen.es.hospital_crud.dto.response.PacienteResponseDTO;

public interface PacienteService {
    PacienteResponseDTO saveNewPaciente(PacienteRequestDTO pacienteDTO);
    Optional<PacienteResponseDTO> updatePaciente(PacienteRequestDTO pacienteDTO);
    Optional<PacienteResponseDTO> getPacienteByName(String name);
}
