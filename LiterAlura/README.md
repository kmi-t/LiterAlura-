# LiterAlura

## Descripción del proyecto
LiterAlura es una aplicación en Java con Spring Boot que permite buscar libros y autores, guardar la información en una base de datos PostgreSQL y mostrar estadísticas básicas sobre los libros.

El proyecto consume la API de [Gutendex](https://gutendex.com/) para obtener información de libros y autores cuando no se encuentra en la base de datos.

---

## Funcionalidades

1. Buscar libro por título:
    - Primero se revisa en la base de datos.
    - Si no está, se consulta la API de Gutendex.
    - Se guarda automáticamente el libro y el autor en la base de datos.

2. Listar todos los libros almacenados.

3. Listar todos los autores almacenados.

4. Listar autores vivos en un año específico:
    - Valida que el usuario ingrese un número válido.
    - Recupera los autores que nacieron antes o en ese año y que no hayan fallecido antes de ese año.

5. Mostrar cantidad de libros por idioma:
    - Muestra cuántos libros hay en español e inglés.

---

## Problema .

Durante el desarrollo, se encontró un inconveniente al intentar usar **PG Admin** para administrar la base de datos.  
El problema consistía en que algunas tablas no se mostraban correctamente y ciertos datos no se podían visualizar ni editar.  
Se solucionó usando directamente **psql** en línea de comandos y asegurando que la configuración de `application.properties` apuntara correctamente a la base de datos PostgreSQL.

---

## Tecnologías usadas

- Java 17
- Spring Boot
- Spring Data JPA
- PostgreSQL
- RestTemplate (para consumo de API externa)
- Maven



