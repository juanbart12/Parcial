package com.example.clinicademo;

import com.example.clinicademo.dto.DoctorDTO;
import com.example.clinicademo.model.Doctor;
import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();

        // Esto le dice a ModelMapper que use el ID de la clínica del Doctor para llenar el clinicaId del DTO.
        modelMapper.addMappings(new PropertyMap<Doctor, DoctorDTO>() {
            @Override
            protected void configure() {
                // source.getClinica().getIdentificador() mapea a destination.setClinicaId()
                map().setClinicaId(source.getClinica().getIdentificador());
            }
        });

        return modelMapper;
    }
}
