package com.coy.acedad.model;

import java.io.Serializable;
import java.util.Objects;

public class ValidacionEdad implements Serializable {
	private static final long serialVersionUID = 1L;
	private String nombre;
	private int edad;
	private boolean mayorDeEdad;
	private String mensaje;
	public ValidacionEdad() {}
	public ValidacionEdad(String nombre, int edad, boolean mayorDeEdad, String mensaje) {
		this.nombre = nombre; this.edad = edad; this.mayorDeEdad = mayorDeEdad; this.mensaje = mensaje;
	}
	public String getNombre() { return nombre; }
	public void setNombre(String nombre) { this.nombre = nombre; }
	public int getEdad() { return edad; }
	public void setEdad(int edad) { this.edad = edad; }
	public boolean isMayorDeEdad() { return mayorDeEdad; }
	public void setMayorDeEdad(boolean mayorDeEdad) { this.mayorDeEdad = mayorDeEdad; }
	public String getMensaje() { return mensaje; }
	public void setMensaje(String mensaje) { this.mensaje = mensaje; }
	@Override public int hashCode() { return Objects.hash(nombre, edad, mayorDeEdad, mensaje); }
	@Override public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null || getClass() != obj.getClass()) return false;
		ValidacionEdad o = (ValidacionEdad) obj;
		return Objects.equals(nombre, o.nombre) && edad == o.edad && mayorDeEdad == o.mayorDeEdad && Objects.equals(mensaje, o.mensaje);
	}
	@Override public String toString() { return "ValidacionEdad [nombre=" + nombre + ", edad=" + edad + ", mayorDeEdad=" + mayorDeEdad + "]"; }
}
