package com.examen.es.hospital_crud.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.examen.es.hospital_crud.entity.Paciente;


public interface PacienteRepository extends JpaRepository<Paciente, Long> {
    Optional<Paciente> findByNombre(String nombre);
}
