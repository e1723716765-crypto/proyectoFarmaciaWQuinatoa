package com.farmacia.wq.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.farmacia.wq.infraestructura.persistencia.jpa.PedidoEntity;

public interface IPedidoRepositorio extends JpaRepository<PedidoEntity, Integer>{

}
