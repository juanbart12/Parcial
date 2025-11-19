package com.example.clinicademo.controller;

import com.example.clinicademo.dto.DoctorDTO;
import com.example.clinicademo.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/doctores")
@CrossOrigin(origins = "*") // Permite el acceso desde el Frontend
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    // ENDPOINT: Obtener todos los doctores
    // URL: GET /api/doctores
    @GetMapping
    public List<DoctorDTO> obtenerTodosDoctores() {
        return doctorService.listarTodos();
    }

    // ENDPOINT: Crear un nuevo doctor y asignarlo a una clínica
    // URL: POST /api/doctores
    @PostMapping
    public DoctorDTO crearDoctor(@RequestBody DoctorDTO doctorDTO) {
        return doctorService.crearDoctor(doctorDTO);
    }

    // ENDPOINT: Eliminar un doctor por ID
    // URL: DELETE /api/doctores/{id}
    @DeleteMapping("/{id}")
    public void eliminarDoctor(@PathVariable Long id) {
        doctorService.eliminarDoctor(id);
    }
}