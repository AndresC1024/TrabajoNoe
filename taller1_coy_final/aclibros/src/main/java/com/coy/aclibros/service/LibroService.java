package com.coy.aclibros.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.coy.aclibros.model.Libro;
import com.coy.aclibros.repository.LibroRepository;

@Service
public class LibroService {

	private final LibroRepository repo = new LibroRepository();

	public LibroService() {
	}

	public List<Libro> obtenerTodos() {
		return repo.findAll();
	}

	public void agregar(Libro libro) {
		repo.save(libro);
	}

	public List<Libro> buscarPorAutor(String autor) {
		return repo.findByAutor(autor);
	}

}
