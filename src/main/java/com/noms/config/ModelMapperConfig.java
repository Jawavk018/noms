package com.noms.config;

import org.modelmapper.ModelMapper;
import org.modelmapper.convention.MatchingStrategies;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();
        modelMapper.getConfiguration()
                .setMatchingStrategy(MatchingStrategies.STRICT) // Ensures strict property matching
                .setFieldMatchingEnabled(true) // Enable field matching
                .setFieldAccessLevel(org.modelmapper.config.Configuration.AccessLevel.PRIVATE); // Access private fields

        // Add any specific mappings if needed, e.g., for UUID to String or custom conversions
        // modelMapper.createTypeMap(Source.class, Destination.class)
        //     .addMapping(src -> src.getSourceField(), Dest::setDestinationField);

        return modelMapper;
    }
}
