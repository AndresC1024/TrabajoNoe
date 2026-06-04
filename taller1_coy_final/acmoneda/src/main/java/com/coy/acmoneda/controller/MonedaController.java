package com.coy.acmoneda.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.coy.acmoneda.model.ConversionMoneda;
import com.coy.acmoneda.service.MonedaService;

@RestController
@RequestMapping("/moneda")
public class MonedaController {
	private final MonedaService service;
	public MonedaController(MonedaService service) { this.service = service; }

	// GET /moneda/convertir?dolares=100
	@GetMapping("/convertir")
	public ResponseEntity<ConversionMoneda> convertir(@RequestParam double dolares) {
		return ResponseEntity.ok(service.convertirDolaresAPesos(dolares));
	}
}
