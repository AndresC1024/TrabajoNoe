package com.coy.accalculadora.model;

import java.io.Serializable;
import java.util.Objects;

public class Resultado implements Serializable {
	private static final long serialVersionUID = 1L;
	private double operandoA;
	private double operandoB;
	private String operacion;
	private Double resultado;
	private String error;
	public Resultado() {}
	public Resultado(double operandoA, double operandoB, String operacion, Double resultado) {
		this.operandoA = operandoA; this.operandoB = operandoB; this.operacion = operacion; this.resultado = resultado;
	}
	public Resultado(double operandoA, double operandoB, String operacion, String error) {
		this.operandoA = operandoA; this.operandoB = operandoB; this.operacion = operacion; this.error = error;
	}
	public double getOperandoA() { return operandoA; }
	public void setOperandoA(double operandoA) { this.operandoA = operandoA; }
	public double getOperandoB() { return operandoB; }
	public void setOperandoB(double operandoB) { this.operandoB = operandoB; }
	public String getOperacion() { return operacion; }
	public void setOperacion(String operacion) { this.operacion = operacion; }
	public Double getResultado() { return resultado; }
	public void setResultado(Double resultado) { this.resultado = resultado; }
	public String getError() { return error; }
	public void setError(String error) { this.error = error; }
	@Override public int hashCode() { return Objects.hash(operandoA, operandoB, operacion, resultado, error); }
	@Override public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null || getClass() != obj.getClass()) return false;
		Resultado o = (Resultado) obj;
		return Double.compare(operandoA, o.operandoA) == 0 && Double.compare(operandoB, o.operandoB) == 0
			&& Objects.equals(operacion, o.operacion) && Objects.equals(resultado, o.resultado) && Objects.equals(error, o.error);
	}
	@Override public String toString() { return "Resultado [op=" + operacion + ", a=" + operandoA + ", b=" + operandoB + ", resultado=" + resultado + "]"; }
}
