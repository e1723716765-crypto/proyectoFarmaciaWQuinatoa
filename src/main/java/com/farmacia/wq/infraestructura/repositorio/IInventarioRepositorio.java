package com.farmacia.wq.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.farmacia.wq.infraestructura.persistencia.jpa.InventarioEntity;

public interface IInventarioRepositorio extends JpaRepository<InventarioEntity, Integer> {

}
