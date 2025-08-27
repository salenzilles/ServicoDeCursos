package dev.saulo.serviço;

import dev.saulo.modelo.Curso;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ServicoCurso implements CrudServico<Curso> {

    private List<Curso> cursos;

    public ServicoCurso() {
        cursos = new ArrayList<>();
        Curso springBoot;
        springBoot = new Curso(1,
                "Começando com Spring Boot 2",
                "Aprenda aplicações reais com Spring Boot 2",
                "https://www.dev.saulo/cursos");

        cursos.add(springBoot);

    }

    @Override
    public List<Curso> list() {
        return cursos;
    }

    @Override
    public Curso create(Curso curso) {
        return null;
    }

    @Override
    public Optional<Curso> get(int id) {
        return Optional.empty();
    }

    @Override
    public void update(Curso curso, int id) {

    }

    @Override
    public void delete(int id) {

    }
}
