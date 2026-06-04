package com.coy.actareas.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.coy.actareas.model.Tarea;

@Repository
public class TareaRepository {

	private List<Tarea> database = new ArrayList<Tarea>();

	public TareaRepository() {
		database.add(new Tarea(1L, "Estudiar Spring Boot", "Revisar anotaciones principales", "pendiente"));
		database.add(new Tarea(2L, "Hacer taller", "Completar los 10 puntos", "pendiente"));
		database.add(new Tarea(3L, "Leer documentacion", "Leer docs oficiales", "completada"));
	}

	public List<Tarea> findAll() {
		return database;
	}

	public void save(Tarea tarea) {
		database.add(tarea);
	}

	public Tarea findById(Long id) {
		return database.stream().filter(t -> t.getId().equals(id)).findFirst().orElse(null);
	}

	public boolean delete(Long id) {
		return database.removeIf(t -> t.getId().equals(id));
	}

}
