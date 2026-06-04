package com.coy.actareas.model;

import java.io.Serializable;
import java.util.Objects;

public class Tarea implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long id;
	private String titulo;
	private String descripcion;
	private String estado; // "pendiente" o "completada"

	public Tarea() {
		super();
		this.estado = "pendiente";
	}

	public Tarea(Long id, String titulo, String descripcion, String estado) {
		super();
		this.id = id;
		this.titulo = titulo;
		this.descripcion = descripcion;
		this.estado = estado;
	}

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getTitulo() { return titulo; }
	public void setTitulo(String titulo) { this.titulo = titulo; }
	public String getDescripcion() { return descripcion; }
	public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
	public String getEstado() { return estado; }
	public void setEstado(String estado) { this.estado = estado; }

	@Override
	public int hashCode() { return Objects.hash(id, titulo, descripcion, estado); }

	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null || getClass() != obj.getClass()) return false;
		Tarea other = (Tarea) obj;
		return Objects.equals(id, other.id) && Objects.equals(titulo, other.titulo)
				&& Objects.equals(descripcion, other.descripcion) && Objects.equals(estado, other.estado);
	}

	@Override
	public String toString() {
		return "Tarea [id=" + id + ", titulo=" + titulo + ", descripcion=" + descripcion + ", estado=" + estado + "]";
	}

}
