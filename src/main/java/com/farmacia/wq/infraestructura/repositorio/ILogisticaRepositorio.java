package com.farmacia.wq.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.farmacia.wq.infraestructura.persistencia.jpa.LogisticaEntity;

public interface ILogisticaRepositorio extends JpaRepository<LogisticaEntity, Integer> {

}
