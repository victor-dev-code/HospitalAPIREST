package com.examen.es.hospital_crud;

import java.math.BigDecimal;

import com.examen.es.hospital_crud.dto.response.DoctorResponseDTO;
import com.examen.es.hospital_crud.entity.Doctor;
import com.examen.es.hospital_crud.entity.Paciente;

public class DataDummy {
    public static final Paciente PACIENTE1;
    public static final Paciente PACIENTE2;
    public static final Paciente PACIENTE3;
    public static final Paciente PACIENTE4;

    public static final Doctor DOCTOR1;
    public static final Doctor DOCTOR2;
    public static final Doctor DOCTOR3;

    public static final DoctorResponseDTO DOCTOR1_DTO;
    public static final DoctorResponseDTO DOCTOR2_DTO;
    public static final DoctorResponseDTO DOCTOR3_DTO;

    static {
        PACIENTE1 = new Paciente(1L, "Juan Pérez", 25);
        PACIENTE2 = new Paciente(2L, "Ana Gómez", 30);
        PACIENTE3 = new Paciente(3L, "Luis Torres", 10);
        PACIENTE4 = new Paciente(4L, "María López", 15);

        DOCTOR1 = new Doctor(1L, "Dr. Carlos Méndez", "Pediatría", BigDecimal.valueOf(32109.89));
        DOCTOR2 = new Doctor(2L, "Dra. Laura Ramírez", "Medicina General", null);
        DOCTOR3 = new Doctor(3L, "Dr. Andrés Silva", "Cardiología", BigDecimal.valueOf(24121.93));

        DOCTOR1_DTO = new DoctorResponseDTO(1L, "Dr. Carlos Méndez", "Pediatría");
        DOCTOR2_DTO = new DoctorResponseDTO(2L, "Dra. Laura Ramírez", "Medicina General");
        DOCTOR3_DTO = new DoctorResponseDTO(3L, "Dr. Andrés Silva", "Cardiología");

    }
}
