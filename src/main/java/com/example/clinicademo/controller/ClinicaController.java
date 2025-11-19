package com.example.clinicademo.controller;

import com.example.clinicademo.dto.ClinicaDTO;
import com.example.clinicademo.service.ClinicaService; // Inyectando la clase concreta
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/clinicas")
@CrossOrigin(origins = "*") // Permite la comunicación con el Frontend
public class ClinicaController {

    @Autowired
    private ClinicaService clinicaService;

    // Listado de todas las clínicas (GET /api/clinicas)
    @GetMapping
    public List<ClinicaDTO> obtenerTodasClinicas() {
        return clinicaService.listarTodas();
    }

    // Crear una nueva clínica (POST /api/clinicas)
    @PostMapping
    public ClinicaDTO crearClinica(@RequestBody ClinicaDTO clinicaDTO) {
        return clinicaService.crearClinica(clinicaDTO);
    }

    // Eliminar una clínica (DELETE /api/clinicas/{id})
    @DeleteMapping("/{id}")
    public void eliminarClinica(@PathVariable Long id) {
        clinicaService.eliminarPorId(id);
    }
}