package com.coy.acsaludo.model;

import java.io.Serializable;
import java.util.Objects;

public class Saludo implements Serializable {
	private static final long serialVersionUID = 1L;
	private String nombre;
	private String mensaje;
	public Saludo() {}
	public Saludo(String nombre, String mensaje) { this.nombre = nombre; this.mensaje = mensaje; }
	public String getNombre() { return nombre; }
	public void setNombre(String nombre) { this.nombre = nombre; }
	public String getMensaje() { return mensaje; }
	public void setMensaje(String mensaje) { this.mensaje = mensaje; }
	@Override public int hashCode() { return Objects.hash(nombre, mensaje); }
	@Override public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null || getClass() != obj.getClass()) return false;
		Saludo other = (Saludo) obj;
		return Objects.equals(nombre, other.nombre) && Objects.equals(mensaje, other.mensaje);
	}
	@Override public String toString() { return "Saludo [nombre=" + nombre + ", mensaje=" + mensaje + "]"; }
}
