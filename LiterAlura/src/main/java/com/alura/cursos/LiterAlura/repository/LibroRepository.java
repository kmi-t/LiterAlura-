
package com.alura.cursos.LiterAlura.repository;

import com.alura.cursos.LiterAlura.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {
    List<Libro> findByTituloContainingIgnoreCase(String titulo);
    Optional<Libro> findByTitulo(String titulo);
    long countByIdioma(String idioma);


}
