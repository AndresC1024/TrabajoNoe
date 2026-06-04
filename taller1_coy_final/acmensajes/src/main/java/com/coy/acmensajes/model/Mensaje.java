package com.coy.acmensajes.model;

import java.io.Serializable;
import java.util.Objects;

public class Mensaje implements Serializable {
	private static final long serialVersionUID = 1L;
	private String contenido;
	public Mensaje() {}
	public Mensaje(String contenido) { this.contenido = contenido; }
	public String getContenido() { return contenido; }
	public void setContenido(String contenido) { this.contenido = contenido; }
	@Override public int hashCode() { return Objects.hash(contenido); }
	@Override public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null || getClass() != obj.getClass()) return false;
		return Objects.equals(contenido, ((Mensaje) obj).contenido);
	}
	@Override public String toString() { return "Mensaje [contenido=" + contenido + "]"; }
}
