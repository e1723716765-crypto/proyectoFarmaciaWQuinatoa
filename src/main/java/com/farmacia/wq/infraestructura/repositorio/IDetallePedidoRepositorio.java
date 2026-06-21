package com.farmacia.wq.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.farmacia.wq.infraestructura.persistencia.jpa.DetallePedidoEntity;

public interface IDetallePedidoRepositorio extends JpaRepository<DetallePedidoEntity, Integer> {

}
