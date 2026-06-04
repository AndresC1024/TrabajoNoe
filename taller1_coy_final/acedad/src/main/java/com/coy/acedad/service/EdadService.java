package com.coy.acedad.service;

import org.springframework.stereotype.Service;
import com.coy.acedad.model.ValidacionEdad;

@Service
public class EdadService {
	public ValidacionEdad validarEdad(String nombre, int edad) {
		boolean mayor = edad >= 18;
		String msg = mayor
			? nombre + " es mayor de edad (" + edad + " a\u00f1os)."
			: nombre + " es menor de edad (" + edad + " a\u00f1os).";
		return new ValidacionEdad(nombre, edad, mayor, msg);
	}
}
