package com.coy.aclibros.model;

import java.io.Serializable;
import java.util.Objects;

public class Libro implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long id;
	private String titulo;
	private String autor;
	private int anioPublicacion;

	public Libro() {
		super();
	}

	public Libro(Long id, String titulo, String autor, int anioPublicacion) {
		super();
		this.id = id;
		this.titulo = titulo;
		this.autor = autor;
		this.anioPublicacion = anioPublicacion;
	}

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getTitulo() { return titulo; }
	public void setTitulo(String titulo) { this.titulo = titulo; }
	public String getAutor() { return autor; }
	public void setAutor(String autor) { this.autor = autor; }
	public int getAnioPublicacion() { return anioPublicacion; }
	public void setAnioPublicacion(int anioPublicacion) { this.anioPublicacion = anioPublicacion; }

	@Override
	public int hashCode() { return Objects.hash(id, titulo, autor, anioPublicacion); }

	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null || getClass() != obj.getClass()) return false;
		Libro other = (Libro) obj;
		return Objects.equals(id, other.id) && Objects.equals(titulo, other.titulo)
				&& Objects.equals(autor, other.autor) && anioPublicacion == other.anioPublicacion;
	}

	@Override
	public String toString() {
		return "Libro [id=" + id + ", titulo=" + titulo + ", autor=" + autor + ", anioPublicacion=" + anioPublicacion + "]";
	}

}
