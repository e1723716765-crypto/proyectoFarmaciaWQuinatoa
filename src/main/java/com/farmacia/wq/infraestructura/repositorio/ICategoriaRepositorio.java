package com.farmacia.wq.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.farmacia.wq.infraestructura.persistencia.jpa.CategoriaEntity;

public interface ICategoriaRepositorio extends JpaRepository<CategoriaEntity, Integer> {
	

}
