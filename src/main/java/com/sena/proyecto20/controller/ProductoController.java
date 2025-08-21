package com.sena.proyecto20.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sena.proyecto20.model.Producto;
import com.sena.proyecto20.model.Usuario;
import com.sena.proyecto20.service.IProductoService;

@Controller
@RequestMapping("/productos")
public class ProductoController {

	// instance LOGGER-
	private final Logger LOGGER = (Logger) LoggerFactory.getLogger(ProductoController.class);

	@Autowired
	private IProductoService productoservice;

	// Method tables
	@GetMapping("")
	public String show(Model model) {
		model.addAttribute("productos", productoservice.findAll());
		return "productos/show";
	}

	@GetMapping("/create")
	public String create() {
		return "productos/create";
	}

	//
	@PostMapping
	public String save(Producto producto) {
		LOGGER.info("Este es el objeto del producto a guardar en la DB{}", producto);
		Usuario u = new Usuario(1, "", "", null, null, null, null, null, null);
		producto.setUsuario(u);
		productoservice.save(producto);
		return "redirect:/productos";
	}

}