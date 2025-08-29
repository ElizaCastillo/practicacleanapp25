package org.esfe.practicacleanapp25.infrastructure.config;

import org.esfe.practicacleanapp25.application.usecase.CheckDbHealthService;
import org.esfe.practicacleanapp25.domain.port.in.CheckDbHealthUseCase;
import org.esfe.practicacleanapp25.domain.port.out.SqlHealthPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/** Wiring: conecta puertos del dominio con adaptadores concretos. */
@Configuration
public class BeanConfig {
    @Bean
    CheckDbHealthUseCase checkDbHealthUseCase(SqlHealthPort port){
        return new CheckDbHealthService(port);
    }
}
