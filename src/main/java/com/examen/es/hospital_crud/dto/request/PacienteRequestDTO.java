package com.examen.es.hospital_crud.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PacienteRequestDTO {
    private Long id;
    private String nombre;
    private Integer edad;
}
