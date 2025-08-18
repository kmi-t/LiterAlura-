package com.alura.cursos.LiterAlura.service;

import com.alura.cursos.LiterAlura.model.Autor;
import com.alura.cursos.LiterAlura.model.Libro;
import com.alura.cursos.LiterAlura.repository.AutorRepository;
import com.alura.cursos.LiterAlura.repository.LibroRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GutendexService {

    private final RestTemplate restTemplate;
    private final LibroRepository libroRepository;
    private final AutorRepository autorRepository;

    public GutendexService(LibroRepository libroRepository, AutorRepository autorRepository) {
        this.restTemplate = new RestTemplate();
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
    }

    public Libro buscarLibroPorTitulo(String titulo) throws Exception {
        String url = "https://gutendex.com/books/?search=" + titulo;
        String json = restTemplate.getForObject(url, String.class);

        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(json);
        JsonNode results = root.get("results");

        if (results != null && results.isArray() && results.size() > 0) {
            JsonNode libroNode = results.get(0);
            String bookTitle = libroNode.get("title").asText();
            String idioma = libroNode.get("languages").get(0).asText();
            int descargas = libroNode.get("download_count").asInt();

            // Solo tomamos el primer autor
            JsonNode autoresNode = libroNode.get("authors");
            String authorName = "Desconocido";
            Integer birthYear = null;
            Integer deathYear = null;
            if (autoresNode != null && autoresNode.isArray() && autoresNode.size() > 0) {
                JsonNode autorNode = autoresNode.get(0);
                authorName = autorNode.get("name").asText();
                birthYear = autorNode.has("birth_year") && !autorNode.get("birth_year").isNull() ? autorNode.get("birth_year").asInt() : null;
                deathYear = autorNode.has("death_year") && !autorNode.get("death_year").isNull() ? autorNode.get("death_year").asInt() : null;
            }

            Autor autor = new Autor(authorName, birthYear, deathYear);
            autorRepository.save(autor);

            Libro libro = new Libro(bookTitle, autor, idioma, descargas);
            libroRepository.save(libro);

            return libro;
        }
        return null;
    }
}



