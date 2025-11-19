package com.example.clinicademo.repository;

import com.example.clinicademo.model.Clinica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
// JpaRepository: Hereda todos los métodos CRUD básicos para la entidad Clinica y su PK (Long)
public interface IClinicaRepository extends JpaRepository<Clinica, Long> {

}
