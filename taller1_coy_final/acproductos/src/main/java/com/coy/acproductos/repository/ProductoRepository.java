package com.coy.acproductos.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.coy.acproductos.model.Producto;

@Repository
public class ProductoRepository {

	private List<Producto> database = new ArrayList<Producto>();

	public ProductoRepository() {
		database.add(new Producto(1L, "Laptop", 2500000.0, "Tecnologia"));
		database.add(new Producto(2L, "Camisa", 45000.0, "Ropa"));
		database.add(new Producto(3L, "Nevera", 1800000.0, "Electrodomesticos"));
	}

	public List<Producto> findAll() {
		return database;
	}

	public void save(Producto producto) {
		database.add(producto);
	}

	public List<Producto> findByCategoria(String categoria) {
		return database.stream()
				.filter(p -> p.getCategoria().equalsIgnoreCase(categoria))
				.collect(Collectors.toList());
	}

}
