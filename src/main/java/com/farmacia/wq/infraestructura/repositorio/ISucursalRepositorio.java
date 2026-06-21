package com.farmacia.wq.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.farmacia.wq.infraestructura.persistencia.jpa.SucursalEntity;

public interface ISucursalRepositorio extends JpaRepository<SucursalEntity, Integer>{

}
