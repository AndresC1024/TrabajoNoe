package com.coy.acsaludo.service;

import org.springframework.stereotype.Service;
import com.coy.acsaludo.model.Saludo;

@Service
public class SaludoService {
	public Saludo saludar(String nombre) {
		return new Saludo(nombre, "\u00a1Hola, " + nombre + "! Bienvenido/a al sistema.");
	}
}
