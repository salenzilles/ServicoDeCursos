package dev.saulo.modelo;

public class Curso {

    private int cursoId;
    private String titulo;
    private String descricao;
    private String link;

    public Curso(int cursoId, String titulo, String descricao, String link) {
        this.cursoId = cursoId;
        this.titulo = titulo;
        this.descricao = descricao;
        this.link = link;
    }

    public int getCursoId() {
        return cursoId;
    }

    public void setCursoId(int cursoId) {
        this.cursoId = cursoId;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    @Override
    public String toString() {
        return "Curso{" +
                "cursoId=" + cursoId +
                ", titulo='" + titulo + '\'' +
                ", descricao='" + descricao + '\'' +
                ", link='" + link + '\'' +
                '}';
    }
}
