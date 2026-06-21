package com.farmacia.wq.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.farmacia.wq.infraestructura.persistencia.jpa.ProveedorEntity;

public interface IProveedorRepositorio extends JpaRepository<ProveedorEntity, Integer>{

}
