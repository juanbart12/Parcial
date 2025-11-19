package com.example.clinicademo.dto;

import lombok.*;

import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class ClinicaDTO {

    // Se mantiene el ID para operaciones de lectura/actualización
    private Long identificador;

    private String nombre;
    private String direccion;
    private Integer cantidadCamas;
    private String ciudad;
    private String nitCreacion;
    private List<DoctorDTO> doctores;
}
