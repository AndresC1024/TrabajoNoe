package com.coy.actareas.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coy.actareas.model.Tarea;
import com.coy.actareas.service.TareaService;

@RestController
@RequestMapping("/tareas")
public class TareaController {

	private final TareaService service;

	public TareaController(TareaService service) {
		this.service = service;
	}

	// GET /tareas
	@GetMapping
	public List<Tarea> getTareas() {
		return service.obtenerTodas();
	}

	// GET /tareas/1
	@GetMapping("/{id}")
	public Tarea getTarea(@PathVariable Long id) {
		return service.buscarPorId(id);
	}

	// POST /tareas  Body: {"id":4,"titulo":"Nueva tarea","descripcion":"Descripcion","estado":"pendiente"}
	@PostMapping
	public String postTarea(@RequestBody Tarea tarea) {
		service.crear(tarea);
		return "Tarea creada correctamente.";
	}

	// PUT /tareas/1  Body: {"titulo":"Tarea editada","descripcion":"Nueva desc","estado":"completada"}
	@PutMapping("/{id}")
	public String putTarea(@PathVariable Long id, @RequestBody Tarea tarea) {
		return service.actualizar(id, tarea) ? "Tarea actualizada correctamente." : "Tarea no encontrada.";
	}

	// DELETE /tareas/1
	@DeleteMapping("/{id}")
	public String deleteTarea(@PathVariable Long id) {
		return service.eliminar(id) ? "Tarea eliminada correctamente." : "Tarea no encontrada.";
	}

}
