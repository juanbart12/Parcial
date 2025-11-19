package com.example.clinicademo.dto;

import lombok.*;
import java.time.LocalDate;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Data
public class DoctorDTO {

    private Long id;
    private String nombre;
    private String especialidad;
    private String email;
    private String telefono;
    private LocalDate fechaContratacion;

    private Long clinicaId;


    public Long getClinicaId() {
        return clinicaId;
    }
}