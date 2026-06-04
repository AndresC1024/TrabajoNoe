package com.coy.accalculadora.service;

import org.springframework.stereotype.Service;
import com.coy.accalculadora.model.Resultado;

@Service
public class CalculadoraService {
	public Resultado sumar(double a, double b) { return new Resultado(a, b, "suma", a + b); }
	public Resultado restar(double a, double b) { return new Resultado(a, b, "resta", a - b); }
	public Resultado multiplicar(double a, double b) { return new Resultado(a, b, "multiplicacion", a * b); }
	public Resultado dividir(double a, double b) {
		if (b == 0) return new Resultado(a, b, "division", "No se puede dividir por cero");
		return new Resultado(a, b, "division", a / b);
	}
}
