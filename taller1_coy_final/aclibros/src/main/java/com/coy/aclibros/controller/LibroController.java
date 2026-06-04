package com.coy.aclibros.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.coy.aclibros.model.Libro;
import com.coy.aclibros.service.LibroService;

@RestController
@RequestMapping("/libros")
public class LibroController {

	private final LibroService service;

	public LibroController(LibroService service) {
		this.service = service;
	}

	// GET /libros
	@GetMapping
	public List<Libro> getLibros() {
		return service.obtenerTodos();
	}

	// POST /libros  Body: {"id":4,"titulo":"Java 21","autor":"Author Name","anioPublicacion":2024}
	@PostMapping
	public String postLibro(@RequestBody Libro libro) {
		service.agregar(libro);
		return "Libro agregado correctamente.";
	}

	// GET /libros/autor?autor=Joshua Bloch
	@GetMapping("/autor")
	public List<Libro> getLibrosPorAutor(@RequestParam String autor) {
		return service.buscarPorAutor(autor);
	}

}
