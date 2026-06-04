package com.coy.acproductos.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.coy.acproductos.model.Producto;
import com.coy.acproductos.repository.ProductoRepository;

@Service
public class ProductoService {

	private final ProductoRepository repo = new ProductoRepository();

	public ProductoService() {
	}

	public List<Producto> obtenerTodos() {
		return repo.findAll();
	}

	public void agregar(Producto producto) {
		repo.save(producto);
	}

	public List<Producto> buscarPorCategoria(String categoria) {
		return repo.findByCategoria(categoria);
	}

}
