package com.coy.actemperatura.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.coy.actemperatura.model.Conversion;
import com.coy.actemperatura.service.TemperaturaService;

@RestController
@RequestMapping("/temperatura")
public class TemperaturaController {
	private final TemperaturaService service;
	public TemperaturaController(TemperaturaService service) { this.service = service; }

	// GET /temperatura/convertir?celsius=100
	@GetMapping("/convertir")
	public ResponseEntity<Conversion> convertir(@RequestParam double celsius) {
		return ResponseEntity.ok(service.celsiusAFahrenheit(celsius));
	}
}
