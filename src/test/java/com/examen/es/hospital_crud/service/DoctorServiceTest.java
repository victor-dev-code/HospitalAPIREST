package com.examen.es.hospital_crud.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;

import com.examen.es.hospital_crud.configuration.ModelMapperConfig;
import com.examen.es.hospital_crud.dto.response.DoctorResponseDTO;
import com.examen.es.hospital_crud.entity.Doctor;
import com.examen.es.hospital_crud.repository.DoctorRepository;
import com.examen.es.hospital_crud.service.Impl.DoctorServiceImpl;

@SpringBootTest
public class DoctorServiceTest {
    @Mock
    private DoctorRepository doctorRepositoryMock;
    @Mock
    private ModelMapperConfig modelMapper;
    @InjectMocks
    private DoctorServiceImpl doctorService;

    private static final Long INVALID_ID = 12L;

    private static final Doctor dummyDoctor = 
        new Doctor(1L, "Dr. Juan Pérez", "Cardiología", BigDecimal.valueOf(32109.89));

    private static final DoctorResponseDTO dummyResponse = 
        new DoctorResponseDTO(1L, "Dr. Juan Pérez", "Cardiología");
    
    
    @BeforeEach
    void SetMocks() {
        when(doctorRepositoryMock.findById(dummyDoctor.getId()))
            .thenReturn(Optional.of(dummyDoctor));

        when(modelMapper.modelMapper().map(
            eq(dummyDoctor), eq(DoctorResponseDTO.class)))
                .thenReturn(dummyResponse);

        
    }

    @Test
    @DisplayName("getById should works")
    void findById() {
        var result = this.doctorService.getById(1L);
        assertEquals(dummyResponse, result);

        assertThrows(NoSuchElementException.class, 
            () -> this.doctorService.getById(INVALID_ID));
    }
    
}
