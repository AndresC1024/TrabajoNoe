package com.coy.acmensajes.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.coy.acmensajes.model.Mensaje;
import com.coy.acmensajes.service.MensajeService;

@RestController
@RequestMapping("/mensaje")
public class MensajeController {
	private final MensajeService service;
	public MensajeController(MensajeService service) { this.service = service; }

	// GET /mensaje
	@GetMapping
	public ResponseEntity<Mensaje> getMensaje() {
		return ResponseEntity.ok(service.obtenerMensajeAleatorio());
	}
}
