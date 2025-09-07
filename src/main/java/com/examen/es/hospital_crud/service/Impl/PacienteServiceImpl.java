package com.examen.es.hospital_crud.service.Impl;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.examen.es.hospital_crud.dto.request.PacienteRequestDTO;
import com.examen.es.hospital_crud.dto.response.PacienteResponseDTO;
import com.examen.es.hospital_crud.entity.Paciente;
import com.examen.es.hospital_crud.repository.PacienteRepository;
import com.examen.es.hospital_crud.service.PacienteService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class PacienteServiceImpl implements PacienteService {
    private final PacienteRepository pacienteRepository;
    private final ModelMapper modelMapper;
    
    @Override
    public PacienteResponseDTO saveNewPaciente(PacienteRequestDTO pacienteDTO) {
        log.info("Se agrega los datos del nuevo paciente {}", pacienteDTO.getNombre());
        Paciente pacienteEntity = modelMapper.map(pacienteDTO, Paciente.class);
        return modelMapper.map(pacienteRepository.save(pacienteEntity), PacienteResponseDTO.class);
    }

    @Override
    public Optional<PacienteResponseDTO> updatePaciente(PacienteRequestDTO pacienteDTO) {
        log.info("Buscando el paciente con el id {}", pacienteDTO.getId());
        Paciente pacienteUpdated = modelMapper.map(pacienteDTO, Paciente.class);
        return pacienteRepository.findById(pacienteDTO.getId()).map(
            pacienteDB -> {
                log.info("Se encuentra el paciente {} que se va a modificar", pacienteDTO.getNombre());
                return modelMapper.map(pacienteRepository.save(pacienteUpdated), PacienteResponseDTO.class);
            }
        );
    }

    @Override
    public Optional<PacienteResponseDTO> getPacienteByName(String name) {
        log.info("Buscando el paciente con el nombre {}", name);
        return pacienteRepository.findByNombre(name).map(
            paciente -> {
                log.info("Se encuentra el paciente {} que se va a modificar", paciente.getNombre());
                return modelMapper.map(name, PacienteResponseDTO.class);
            }
        );
    }
    
}
