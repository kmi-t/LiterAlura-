package com.alura.cursos.LiterAlura.model;

import jakarta.persistence.*;

@Entity
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private Integer anioPublicacion;
    private String genero;
    private String sinopsis;
    private String portada;
    private String idioma; // ahora incluido en la clase

    @ManyToOne
    @JoinColumn(name = "autor_id")
    private Autor autor;

    // Constructor vacío
    public Libro() {}

    // Constructor completo
    public Libro(String titulo, Integer anioPublicacion, String genero, String sinopsis, String portada, Autor autor, String idioma) {
        this.titulo = titulo;
        this.anioPublicacion = anioPublicacion;
        this.genero = genero;
        this.sinopsis = sinopsis;
        this.portada = portada;
        this.autor = autor;
        this.idioma = idioma;
    }

    // Constructor para la API / estadísticas
    public Libro(String titulo, Autor autor, String idioma, int anioPublicacion) {
        this.titulo = titulo;
        this.autor = autor;
        this.idioma = idioma;
        this.anioPublicacion = anioPublicacion;
    }

    // Getters y setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public Integer getAnioPublicacion() { return anioPublicacion; }
    public void setAnioPublicacion(Integer anioPublicacion) { this.anioPublicacion = anioPublicacion; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public String getSinopsis() { return sinopsis; }
    public void setSinopsis(String sinopsis) { this.sinopsis = sinopsis; }

    public String getPortada() { return portada; }
    public void setPortada(String portada) { this.portada = portada; }

    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) { this.idioma = idioma; }

    public Autor getAutor() { return autor; }
    public void setAutor(Autor autor) { this.autor = autor; }

    @Override
    public String toString() {
        return "Libro{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", autor=" + (autor != null ? autor.getNombre() : "desconocido") +
                ", anioPublicacion=" + anioPublicacion +
                ", genero='" + genero + '\'' +
                ", idioma='" + idioma + '\'' +
                ", portada='" + portada + '\'' +
                ", sinopsis='" + (sinopsis != null ? sinopsis.substring(0, Math.min(30, sinopsis.length())) + "..." : "sin datos") + '\'' +
                '}';
    }
}
