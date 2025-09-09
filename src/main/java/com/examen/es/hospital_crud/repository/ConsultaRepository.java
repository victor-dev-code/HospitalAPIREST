package com.examen.es.hospital_crud.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.examen.es.hospital_crud.entity.Consulta;
import com.examen.es.hospital_crud.entity.Paciente;


public interface ConsultaRepository extends JpaRepository<Consulta, Long> {
    Page<Paciente> findPacienteByDoctor(Long id, Pageable pageable);
}
