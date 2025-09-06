package com.examen.es.hospital_crud.dto.request;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DoctorRequestDTO {
    private Long id;
    private String nombre;
    private String especialidad;
    private BigDecimal salarioMensual;
}
