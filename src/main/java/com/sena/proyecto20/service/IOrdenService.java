package com.sena.proyecto20.service;


import java.util.List;
import java.util.Optional;

import com.sena.proyecto20.model.Orden;
import com.sena.proyecto20.model.Usuario;




public interface IOrdenService {
		public Orden save(Orden orden);
		public Optional<Orden> findbyId(Integer id);
		 List<Orden>findAll();
	     List<Orden>findUsuario(Usuario usuario);
	     public String generarNumeroOrden();

	}
