package com.example.clinicademo;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean; // Importar la anotación Bean

@SpringBootApplication
public class ClinicaDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClinicaDemoApplication.class, args);

    }
}