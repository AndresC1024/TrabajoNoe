package com.coy.actareas.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.coy.actareas.model.Tarea;
import com.coy.actareas.repository.TareaRepository;

@Service
public class TareaService {

	private final TareaRepository repo = new TareaRepository();

	public TareaService() {
	}

	public List<Tarea> obtenerTodas() {
		return repo.findAll();
	}

	public void crear(Tarea tarea) {
		repo.save(tarea);
	}

	public Tarea buscarPorId(Long id) {
		return repo.findById(id);
	}

	public boolean actualizar(Long id, Tarea mod) {
		Tarea existe = buscarPorId(id);
		if (existe != null) {
			existe.setTitulo(mod.getTitulo());
			existe.setDescripcion(mod.getDescripcion());
			existe.setEstado(mod.getEstado());
			return true;
		}
		return false;
	}

	public boolean eliminar(Long id) {
		return repo.delete(id);
	}

}
