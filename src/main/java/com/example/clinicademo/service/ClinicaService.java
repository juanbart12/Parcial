package com.example.clinicademo.service;

import com.example.clinicademo.dto.ClinicaDTO;
import com.example.clinicademo.model.Clinica;
import com.example.clinicademo.repository.IClinicaRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClinicaService {

    @Autowired
    private IClinicaRepository clinicaRepository;

    @Autowired
    private ModelMapper modelMapper;

    //  Listado de todas las clínicas
    public List<ClinicaDTO> listarTodas() {
        List<Clinica> clinicas = clinicaRepository.findAll();
        // Conversión de List<Clinica> a List<ClinicaDTO> usando ModelMapper
        return clinicas.stream()
                .map(clinica -> modelMapper.map(clinica, ClinicaDTO.class))
                .collect(Collectors.toList());
    }

    //  Insertar nuevas clínicas
    public ClinicaDTO crearClinica(ClinicaDTO clinicaDTO) {
        // Conversión de DTO a Entidad antes de guardar
        Clinica clinica = modelMapper.map(clinicaDTO, Clinica.class);

        Clinica nuevaClinica = clinicaRepository.save(clinica);

        // Devolver la entidad guardada convertida a DTO
        return modelMapper.map(nuevaClinica, ClinicaDTO.class);
    }

    // Método CRUD adicional para el controlador
    public void eliminarPorId(Long id) {
        clinicaRepository.deleteById(id);
    }
}