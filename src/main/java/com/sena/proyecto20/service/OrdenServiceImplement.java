package com.sena.proyecto20.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sena.proyecto20.model.Orden;
import com.sena.proyecto20.model.Usuario;
import com.sena.proyecto20.repository.IOrdenRepository;

@Service
public class OrdenServiceImplement implements IOrdenService{
	
	@Autowired
	private IOrdenRepository OrdenRepository;

	@Override
	public Orden save(Orden orden) {
		// TODO Auto-generated method stub
		return OrdenRepository.save(orden);
	}

	@Override
	public Optional<Orden> findbyId(Integer id) {
		// TODO Auto-generated method stub
		return OrdenRepository.findById(id);
	}

	@Override
	public List<Orden> findAll() {
		// TODO Auto-generated method stub
		return OrdenRepository.findAll();
	}

	@Override
	public List<Orden> findUsuario(Usuario usuario) {
		// TODO Auto-generated method stub
		return OrdenRepository.findByUsuario(usuario);
	}

	@Override
	public String generarNumeroOrden() {
		int numero = 0;
		
		String numeroConcatenado = "";
		
		List<Orden> ordenes = findAll();
		List<Integer> numeros = new ArrayList<Integer>();
		
		//funciones de java8
		//una variable anonima
		
		ordenes.stream().forEach(o -> numeros.add(Integer.parseInt(o.getNumero())));
		//validación
		
		if (ordenes.isEmpty()) {
			numero=1;
		}else {
			numero = numeros.stream().max(Integer::compare).get();
			numero++;
		}
		if (numero < 10) {
			numeroConcatenado = "T000000000"+ String.valueOf(numero);
		}else if (numero < 100) {
			numeroConcatenado = "T00000000"+ String.valueOf(numero);
		}else if (numero < 1000) {
			numeroConcatenado = "T0000000"+ String.valueOf(numero);
		}
		
		
		return numeroConcatenado;
	}

	

}

