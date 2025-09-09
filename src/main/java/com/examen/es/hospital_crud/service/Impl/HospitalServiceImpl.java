package com.examen.es.hospital_crud.service.Impl;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.examen.es.hospital_crud.dto.response.ConsultaResponseDTO;
import com.examen.es.hospital_crud.dto.response.PacienteResponseDTO;
import com.examen.es.hospital_crud.entity.Consulta;
import com.examen.es.hospital_crud.entity.Doctor;
import com.examen.es.hospital_crud.entity.Paciente;
import com.examen.es.hospital_crud.exception.ResourceNotFoundException;
import com.examen.es.hospital_crud.repository.DoctorRepository;
import com.examen.es.hospital_crud.repository.ConsultaRepository;
import com.examen.es.hospital_crud.repository.PacienteRepository;
import com.examen.es.hospital_crud.service.HospitalService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class HospitalServiceImpl implements HospitalService {
    private final ConsultaRepository consultaRepository;
    private final PacienteRepository pacienteRepository;
    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;

    @Override
    public ConsultaResponseDTO asignarDoctor(Long pacienteId, Long doctorId) {
        log.info("Buscando si existe la informacion del paciente con el id {}", pacienteId);
        Paciente paciente = pacienteRepository.findById(pacienteId).orElseThrow(
            () -> new ResourceNotFoundException("Paciente no encontrado con el id " + pacienteId)
        );

        log.info("Buscando si existe la informacion del doctor con el id {}", doctorId);
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow(
            () -> new ResourceNotFoundException("Doctor no encontrado con el id " + doctorId)
        );

        log.info("Asignando el doctor {} al paciente {}", doctor.getNombre(), paciente.getNombre());

        Consulta nuevaConsulta = new Consulta("En consulta", doctor, paciente);
        Consulta consultaGuardada = consultaRepository.save(nuevaConsulta);

        return modelMapper.map(consultaGuardada, ConsultaResponseDTO.class);

    }

    @Override
    public List<ConsultaResponseDTO> listarPacientesPorDoctor(Long id) {
        return null;
    }
    
}
