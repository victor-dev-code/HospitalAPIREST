package com.examen.es.hospital_crud.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.examen.es.hospital_crud.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long>{
    Optional<Doctor> findByNombre(String nombre);
}
