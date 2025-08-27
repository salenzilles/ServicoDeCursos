package dev.saulo.config;

import dev.saulo.serviço.ServicoCurso;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean("servicoCurso")
    public ServicoCurso getServicoCurso() {
        return new ServicoCurso();
    }
}
