package com.example.pc1.ConfigurationMapper;


import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MapperConfi {
    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }
}