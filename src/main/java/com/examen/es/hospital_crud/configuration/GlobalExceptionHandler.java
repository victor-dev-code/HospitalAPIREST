package com.examen.es.hospital_crud.configuration;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.examen.es.hospital_crud.exception.ErrorDTO;
import com.examen.es.hospital_crud.exception.ResourceNotFoundException;

public class GlobalExceptionHandler {
    
    public ResponseEntity<Object> handlerResourceNotFound(ResourceNotFoundException ex) {
        ErrorDTO errorDTO = new ErrorDTO(
            ex.getMessage(),
            "Recurso no encontrado",
            HttpStatus.NOT_FOUND.value(),
            LocalDateTime.now()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorDTO);
    }
}
