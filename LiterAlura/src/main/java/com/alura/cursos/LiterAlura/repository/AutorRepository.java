package com.alura.cursos.LiterAlura.repository;

import com.alura.cursos.LiterAlura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AutorRepository extends JpaRepository<Autor, Long> {

    // Autores con nacimiento <= año y fallecimiento >= año
    List<Autor> findByAnioNacimientoLessThanEqualAndAnioFallecimientoGreaterThanEqual(
            Integer anioNacimiento, Integer anioFallecimiento
    );

    // Autores con nacimiento <= año y sin fallecimiento registrado (siguen vivos)
    List<Autor> findByAnioNacimientoLessThanEqualAndAnioFallecimientoIsNull(
            Integer anioNacimiento
    );
}




