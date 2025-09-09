package com.examen.es.hospital_crud.service;

import java.util.List;

import com.examen.es.hospital_crud.dto.response.ConsultaResponseDTO;

public interface HospitalService {
    ConsultaResponseDTO asignarDoctor(Long pacienteId, Long doctorId);
    List<ConsultaResponseDTO> listarPacientesPorDoctor(Long id); 
}
