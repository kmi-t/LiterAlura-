package com.alura.cursos.LiterAlura.config;

import com.alura.cursos.LiterAlura.model.Autor;
import com.alura.cursos.LiterAlura.model.Libro;
import com.alura.cursos.LiterAlura.repository.AutorRepository;
import com.alura.cursos.LiterAlura.repository.LibroRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final AutorRepository autorRepository;
    private final LibroRepository libroRepository;

    public DataLoader(AutorRepository autorRepository, LibroRepository libroRepository) {
        this.autorRepository = autorRepository;
        this.libroRepository = libroRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Crear autores
        Autor autor1 = new Autor("Gabriel García Márquez", 1927, 2014);
        Autor autor2 = new Autor("Jane Austen", 1775, 1817);
        autorRepository.save(autor1);
        autorRepository.save(autor2);

        // Crear libros asociados
        Libro libro1 = new Libro("Cien años de soledad", autor1, "Realismo mágico", 1967);
        Libro libro2 = new Libro("Orgullo y Prejuicio", autor2, "Romántico", 1813);
        libroRepository.save(libro1);
        libroRepository.save(libro2);

        System.out.println("Autores y libros insertados automáticamente!");
    }
}





