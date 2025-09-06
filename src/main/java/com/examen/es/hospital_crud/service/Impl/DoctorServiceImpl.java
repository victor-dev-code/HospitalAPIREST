package com.examen.es.hospital_crud.service.Impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.examen.es.hospital_crud.dto.request.DoctorRequestDTO;
import com.examen.es.hospital_crud.dto.response.DoctorResponseDTO;
import com.examen.es.hospital_crud.entity.Doctor;
import com.examen.es.hospital_crud.repository.DoctorRepository;
import com.examen.es.hospital_crud.service.DoctorService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {
    private final DoctorRepository doctorRepository;
    private final ModelMapper modelMapper;

    @Override
    public DoctorResponseDTO saveDoctor(DoctorRequestDTO doctorDTO) {
        log.info("Se agrega los datos del nuevo doctor {}", doctorDTO.getNombre());
        Doctor doctorEntity = modelMapper.map(doctorDTO, Doctor.class);
        return modelMapper.map(doctorRepository.save(doctorEntity), DoctorResponseDTO.class);
    }

    @Override
    public Optional<DoctorResponseDTO> getById(Long id) {
        log.info("Buscando información del doctor con el id: {}", id);
        return doctorRepository.findById(id).map(
            doctor -> {
                log.info("Se ha encontrado el usuario con el id: {}", id);
                return modelMapper.map(doctor, DoctorResponseDTO.class);
            }
        );
    }

    @Override
    public List<DoctorResponseDTO> getAllDoctors() {
        log.info("Buscando la información de todos los doctore...");
        return doctorRepository.findAll().stream().map(
            doctor -> {
                log.info("Se obtiene la información de los doctores registrados");
                return modelMapper.map(doctor, DoctorResponseDTO.class);
            }
        ).collect(Collectors.toList());
    }

    @Override
    public Optional<DoctorResponseDTO> getDoctorByName(String name) {
        log.info("Buscando el doctor con el nombre {}", name);
        return doctorRepository.findByNombre(name).map(
            doctor -> {
                log.info("Se ha encontrado el doctor con el nombre", name);
                return modelMapper.map(name, DoctorResponseDTO.class);
            }
        );
    }

    @Override
    public Optional<DoctorResponseDTO> updateDoctor(DoctorRequestDTO doctorDTO) {
        log.info("Buscando el doctor con el id {}", doctorDTO.getId());
        Doctor doctorUpdated = modelMapper.map(doctorDTO, Doctor.class);
        return doctorRepository.findById(doctorDTO.getId()).map(
            doctorDB -> {
                log.info("Se encuentra el doctor {} que se va a modificar", doctorDTO.getNombre());
                return modelMapper.map(doctorRepository.save(doctorUpdated), DoctorResponseDTO.class);
            }
        );
    }
    
}
