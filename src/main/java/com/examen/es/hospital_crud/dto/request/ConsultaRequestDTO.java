package com.examen.es.hospital_crud.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ConsultaRequestDTO {
    private Long idDoctor;
    private Long idPaciente;
    private String estatus;
}
