package com.sena.proyecto20.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



import com.sena.proyecto20.model.Orden;
import com.sena.proyecto20.model.Usuario;

@Repository
public interface IOrdenRepository extends JpaRepository<Orden, Integer> {
	
	List <Orden> findByUsuario(Usuario Usuario);

}
