package com.coy.acproductos.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.coy.acproductos.model.Producto;
import com.coy.acproductos.service.ProductoService;

@RestController
@RequestMapping("/productos")
public class ProductoController {

	private final ProductoService service;

	public ProductoController(ProductoService service) {
		this.service = service;
	}

	// GET /productos
	@GetMapping
	public List<Producto> getProductos() {
		return service.obtenerTodos();
	}

	// POST /productos  Body: {"id":4,"nombre":"Televisor","precio":900000,"categoria":"Electrodomesticos"}
	@PostMapping
	public String postProducto(@RequestBody Producto producto) {
		service.agregar(producto);
		return "Producto agregado correctamente.";
	}

	// GET /productos/categoria?categoria=Tecnologia
	@GetMapping("/categoria")
	public List<Producto> getProductosPorCategoria(@RequestParam String categoria) {
		return service.buscarPorCategoria(categoria);
	}

}
