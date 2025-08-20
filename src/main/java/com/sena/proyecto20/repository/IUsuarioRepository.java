package com.sena.proyecto20.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sena.proyecto20.model.Usuario;

@Repository

public interface IUsuarioRepository extends JpaRepository<Usuario, Integer> {
	Optional<Usuario>findByEmail(String email);

}
