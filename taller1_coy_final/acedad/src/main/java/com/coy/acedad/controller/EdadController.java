package com.coy.acedad.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.coy.acedad.model.ValidacionEdad;
import com.coy.acedad.service.EdadService;

@RestController
@RequestMapping("/edad")
public class EdadController {
	private final EdadService service;
	public EdadController(EdadService service) { this.service = service; }

	// GET /edad/validar?nombre=Juan&edad=17
	@GetMapping("/validar")
	public ResponseEntity<ValidacionEdad> validar(@RequestParam String nombre, @RequestParam int edad) {
		return ResponseEntity.ok(service.validarEdad(nombre, edad));
	}
}
