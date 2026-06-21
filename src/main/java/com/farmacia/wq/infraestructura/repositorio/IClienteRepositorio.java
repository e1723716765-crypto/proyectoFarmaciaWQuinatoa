package com.farmacia.wq.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.farmacia.wq.infraestructura.persistencia.jpa.ClienteEntity;

public interface IClienteRepositorio extends JpaRepository<ClienteEntity, Integer> {

}
