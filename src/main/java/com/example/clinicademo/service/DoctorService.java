package com.example.clinicademo.service;

import com.example.clinicademo.dto.DoctorDTO;
import com.example.clinicademo.model.Doctor;
import com.example.clinicademo.model.Clinica;
import com.example.clinicademo.repository.IDoctorRepository;
import com.example.clinicademo.repository.IClinicaRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DoctorService {

    @Autowired
    private IDoctorRepository doctorRepository;

    @Autowired
    private IClinicaRepository clinicaRepository;

    @Autowired
    private ModelMapper modelMapper;

    // LISTAR TODOS los doctores
    public List<DoctorDTO> listarTodos() {
        List<Doctor> doctores = doctorRepository.findAll();
        return doctores.stream()
                .map(doctor -> modelMapper.map(doctor, DoctorDTO.class))
                .collect(Collectors.toList());
    }

    // CREAR un nuevo doctor
    public DoctorDTO crearDoctor(DoctorDTO doctorDTO) {
        if (doctorDTO == null || doctorDTO.getClinicaId() == null) {
            throw new IllegalArgumentException("DoctorDTO o clinicaId no puede ser nulo.");
        }

        // 1. Convertir DTO a Entidad Doctor
        Doctor doctor = modelMapper.map(doctorDTO, Doctor.class);

        // 2. Buscar y asignar la entidad Clinica usando el ID (FK)
        Clinica clinica = clinicaRepository.findById(doctorDTO.getClinicaId())
                .orElseThrow(() -> new RuntimeException("Clínica no encontrada con ID: " + doctorDTO.getClinicaId()));

        doctor.setClinica(clinica);

        // 3. Guardar y devolver el DTO
        Doctor nuevoDoctor = doctorRepository.save(doctor);
        return modelMapper.map(nuevoDoctor, DoctorDTO.class);
    }

    // ELIMINAR un doctor
    public void eliminarDoctor(Long id) {
        doctorRepository.deleteById(id);
    }
}