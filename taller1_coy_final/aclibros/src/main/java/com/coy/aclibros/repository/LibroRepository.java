package com.coy.aclibros.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.coy.aclibros.model.Libro;

@Repository
public class LibroRepository {

	private List<Libro> database = new ArrayList<Libro>();

	public LibroRepository() {
		database.add(new Libro(1L, "Clean Code", "Robert C. Martin", 2008));
		database.add(new Libro(2L, "Effective Java", "Joshua Bloch", 2018));
		database.add(new Libro(3L, "Spring in Action", "Craig Walls", 2022));
	}

	public List<Libro> findAll() {
		return database;
	}

	public void save(Libro libro) {
		database.add(libro);
	}

	public List<Libro> findByAutor(String autor) {
		return database.stream()
				.filter(l -> l.getAutor().equalsIgnoreCase(autor))
				.collect(Collectors.toList());
	}

}
