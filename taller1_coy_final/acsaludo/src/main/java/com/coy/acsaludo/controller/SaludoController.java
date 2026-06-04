package com.coy.acsaludo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.coy.acsaludo.model.Saludo;
import com.coy.acsaludo.service.SaludoService;

@RestController
@RequestMapping("/saludo")
public class SaludoController {
	private final SaludoService service;
	public SaludoController(SaludoService service) { this.service = service; }

	// GET /saludo?nombre=Carlos
	@GetMapping
	public ResponseEntity<Saludo> getSaludo(@RequestParam String nombre) {
		return ResponseEntity.ok(service.saludar(nombre));
	}
}
