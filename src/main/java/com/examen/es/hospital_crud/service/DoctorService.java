package com.examen.es.hospital_crud.service;

import java.util.List;
import java.util.Optional;

import com.examen.es.hospital_crud.dto.request.DoctorRequestDTO;
import com.examen.es.hospital_crud.dto.response.DoctorResponseDTO;

public interface DoctorService {
    DoctorResponseDTO saveDoctor(DoctorRequestDTO doctorDTO);
    Optional<DoctorResponseDTO> getById(Long id);
    List<DoctorResponseDTO> getAllDoctors();
    Optional<DoctorResponseDTO> getDoctorByName(String name);
    Optional<DoctorResponseDTO> updateDoctor(DoctorRequestDTO doctorDTO);
}
