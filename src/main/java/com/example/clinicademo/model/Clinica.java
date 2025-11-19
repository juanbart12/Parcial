package com.example.clinicademo.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "clinicas")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString
public class Clinica {

    // Identificador (PK) autogenerado
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long identificador;

    private String nombre;
    private String direccion;

    @Column(name = "cantidad_camas")
    private Integer cantidadCamas;

    private String ciudad;


    @Column(name = "nit_creacion")
    private String nitCreacion;


    @OneToMany(mappedBy = "clinica", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Doctor> doctores;
}