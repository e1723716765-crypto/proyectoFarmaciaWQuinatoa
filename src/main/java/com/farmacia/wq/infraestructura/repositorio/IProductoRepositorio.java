package com.farmacia.wq.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.farmacia.wq.infraestructura.persistencia.jpa.ProductoEntity;

public interface IProductoRepositorio extends JpaRepository<ProductoEntity, Integer> {

}
