package com.alura.cursos.LiterAlura;

import com.alura.cursos.LiterAlura.model.Autor;
import com.alura.cursos.LiterAlura.model.Libro;
import com.alura.cursos.LiterAlura.repository.AutorRepository;
import com.alura.cursos.LiterAlura.repository.LibroRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class LiterAluraApplication implements CommandLineRunner {

	@Autowired
	private LibroRepository libroRepository;

	@Autowired
	private AutorRepository autorRepository;

	private final RestTemplate restTemplate = new RestTemplate();
	private final Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		SpringApplication.run(LiterAluraApplication.class, args);
	}

	@Override
	public void run(String... args) {
		System.out.println("Aplicación iniciada correctamente");

		int opcion = -1;
		do {
			mostrarMenu();
			try {
				opcion = Integer.parseInt(sc.nextLine());
			} catch (NumberFormatException e) {
				System.out.println("Opción inválida, ingresa un número.");
				continue;
			}

			switch (opcion) {
				case 1 -> buscarYGuardarLibro();
				case 2 -> listarLibros();
				case 3 -> listarAutores();
				case 4 -> listarAutoresVivosEnAnio();
				case 5 -> mostrarEstadisticasPorIdioma();
				case 6 -> System.out.println("finalizando el programa...");
				default -> System.out.println("Opción no válida.");
			}

		} while (opcion != 6);

		sc.close();
	}

	private void mostrarMenu() {
		System.out.println("""
                **** MENÚ ****
                1. Buscar libro por título
                2. Listar todos los libros
                3. Listar todos los autores
                4. Listar autores vivos en un año
                5. Mostrar cantidad de libros por idioma
                6. Salir
                Ingresa tu opción:""");
	}

	private void buscarYGuardarLibro() {
		System.out.print("Ingresa el título del libro a buscar: ");
		String titulo = sc.nextLine();

		// Buscar primero en la base de datos
		List<Libro> librosEncontrados = libroRepository.findByTituloContainingIgnoreCase(titulo);
		if (!librosEncontrados.isEmpty()) {
			System.out.println("Libros encontrados en la base de datos:");
			librosEncontrados.forEach(System.out::println);
			return;
		}

		// Si no está, buscar en la API
		try {
			String url = "https://gutendex.com/books/?search=" + titulo.replace(" ", "%20");
			String response = restTemplate.getForObject(url, String.class);

			ObjectMapper mapper = new ObjectMapper();
			JsonNode root = mapper.readTree(response);
			JsonNode results = root.get("results");

			if (results != null && results.isArray() && results.size() > 0) {
				JsonNode libroJson = results.get(0);

				String bookTitle = libroJson.get("title").asText();
				String idioma = libroJson.get("languages").get(0).asText();
				int anioPublicacion = libroJson.get("download_count").asInt(); // ejemplo, no es exacto

				JsonNode autorJson = libroJson.get("authors").get(0);
				String authorName = autorJson.get("name").asText();
				Integer birthYear = autorJson.get("birth_year").isNull() ? null : autorJson.get("birth_year").asInt();
				Integer deathYear = autorJson.get("death_year").isNull() ? null : autorJson.get("death_year").asInt();

				Autor autor = new Autor(authorName, birthYear, deathYear);
				autorRepository.save(autor);

				Libro libro = new Libro(bookTitle, autor, "Desconocido", anioPublicacion);
				libro.setIdioma(idioma);
				libroRepository.save(libro);

				System.out.println("Libro guardado: " + libro);

			} else {
				System.out.println("No se encontró ningún libro con ese título en la API.");
			}
		} catch (Exception e) {
			System.out.println("Error al buscar libro: " + e.getMessage());
		}
	}

	private void listarLibros() {
		List<Libro> libros = libroRepository.findAll();
		if (libros.isEmpty()) {
			System.out.println("No hay libros disponibles.");
		} else {
			libros.forEach(System.out::println);
		}
	}

	private void listarAutores() {
		List<Autor> autores = autorRepository.findAll();
		if (autores.isEmpty()) {
			System.out.println("No hay autores disponibles.");
		} else {
			autores.forEach(System.out::println);
		}
	}

	private void listarAutoresVivosEnAnio() {
		System.out.print("Ingresa el año para consultar autores vivos: ");
		int anioConsulta;
		try {
			anioConsulta = Integer.parseInt(sc.nextLine());
		} catch (NumberFormatException e) {
			System.out.println("Valor inválido. Debes ingresar un número.");
			return;
		}

		// Autores que nacieron <= año y fallecieron >= año
		List<Autor> vivosPorFechas = autorRepository
				.findByAnioNacimientoLessThanEqualAndAnioFallecimientoGreaterThanEqual(anioConsulta, anioConsulta);

		// Autores que nacieron <= año y sin fallecimiento registrado
		List<Autor> vivosSinFallecimiento = autorRepository
				.findByAnioNacimientoLessThanEqualAndAnioFallecimientoIsNull(anioConsulta);

		// Combinar resultados
		vivosPorFechas.addAll(vivosSinFallecimiento);

		if (vivosPorFechas.isEmpty()) {
			System.out.println("No hay autores vivos en el año " + anioConsulta + ".");
		} else {
			System.out.println("Autores vivos en el año " + anioConsulta + ":");
			vivosPorFechas.forEach(a -> System.out.println("- " + a.getNombre()));
		}
	}

	private void mostrarEstadisticasPorIdioma() {
		long cantidadEspanol = libroRepository.countByIdioma("es");
		long cantidadIngles = libroRepository.countByIdioma("en");

		System.out.println("Cantidad de libros en español: " + cantidadEspanol);
		System.out.println("Cantidad de libros en inglés: " + cantidadIngles);
	}
}








