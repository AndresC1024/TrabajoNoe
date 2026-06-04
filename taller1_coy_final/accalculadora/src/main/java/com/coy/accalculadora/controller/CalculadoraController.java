package com.coy.accalculadora.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.coy.accalculadora.model.Resultado;
import com.coy.accalculadora.service.CalculadoraService;

@RestController
@RequestMapping("/calculadora")
public class CalculadoraController {
	private final CalculadoraService service;
	public CalculadoraController(CalculadoraService service) { this.service = service; }

	// GET /calculadora/sumar?a=10&b=5
	@GetMapping("/sumar")
	public ResponseEntity<Resultado> sumar(@RequestParam double a, @RequestParam double b) {
		return ResponseEntity.ok(service.sumar(a, b));
	}

	// GET /calculadora/restar?a=10&b=5
	@GetMapping("/restar")
	public ResponseEntity<Resultado> restar(@RequestParam double a, @RequestParam double b) {
		return ResponseEntity.ok(service.restar(a, b));
	}

	// GET /calculadora/multiplicar?a=10&b=5
	@GetMapping("/multiplicar")
	public ResponseEntity<Resultado> multiplicar(@RequestParam double a, @RequestParam double b) {
		return ResponseEntity.ok(service.multiplicar(a, b));
	}

	// GET /calculadora/dividir?a=10&b=5
	@GetMapping("/dividir")
	public ResponseEntity<Resultado> dividir(@RequestParam double a, @RequestParam double b) {
		Resultado r = service.dividir(a, b);
		return r.getError() != null ? ResponseEntity.badRequest().body(r) : ResponseEntity.ok(r);
	}
}
