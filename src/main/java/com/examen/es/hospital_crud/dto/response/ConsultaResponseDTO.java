package com.examen.es.hospital_crud.dto.response;

import java.time.LocalDateTime;


import com.examen.es.hospital_crud.entity.Doctor;
import com.examen.es.hospital_crud.entity.Paciente;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConsultaResponseDTO {
    private Long id;
    private Doctor doctor;
    private Paciente paciente;
    private LocalDateTime fechaIngreso;
    private LocalDateTime horaSalida;
}
