package dev.saulo;

import dev.saulo.config.AppConfig;
import dev.saulo.serviço.ServicoCurso;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Application {
    public static void main(String[] args) {

        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(AppConfig.class);
        ServicoCurso servico = applicationContext.getBean("servicoCurso", ServicoCurso.class);
        System.out.println(servico.list());
    }
}
