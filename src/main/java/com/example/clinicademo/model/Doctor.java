package com.example.clinicademo.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "doctores")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // PK

    private String nombre;
    private String especialidad;
    private String email;
    private String telefono;

    @Column(name = "fecha_contratacion")
    private LocalDate fechaContratacion;

    @ManyToOne
    @JoinColumn(name = "clinica_id", nullable = false) // FK en la tabla 'doctores'
    private Clinica clinica;
}