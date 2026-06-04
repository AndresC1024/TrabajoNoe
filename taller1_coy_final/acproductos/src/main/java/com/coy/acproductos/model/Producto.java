package com.coy.acproductos.model;

import java.io.Serializable;
import java.util.Objects;

public class Producto implements Serializable {

	private static final long serialVersionUID = 1L;

	private Long id;
	private String nombre;
	private double precio;
	private String categoria;

	public Producto() {
		super();
	}

	public Producto(Long id, String nombre, double precio, String categoria) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.precio = precio;
		this.categoria = categoria;
	}

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }
	public String getNombre() { return nombre; }
	public void setNombre(String nombre) { this.nombre = nombre; }
	public double getPrecio() { return precio; }
	public void setPrecio(double precio) { this.precio = precio; }
	public String getCategoria() { return categoria; }
	public void setCategoria(String categoria) { this.categoria = categoria; }

	@Override
	public int hashCode() { return Objects.hash(id, nombre, precio, categoria); }

	@Override
	public boolean equals(Object obj) {
		if (this == obj) return true;
		if (obj == null || getClass() != obj.getClass()) return false;
		Producto other = (Producto) obj;
		return Objects.equals(id, other.id) && Objects.equals(nombre, other.nombre)
				&& Double.compare(precio, other.precio) == 0 && Objects.equals(categoria, other.categoria);
	}

	@Override
	public String toString() {
		return "Producto [id=" + id + ", nombre=" + nombre + ", precio=" + precio + ", categoria=" + categoria + "]";
	}

}
