package com.farmacia.wq.infraestructura.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.farmacia.wq.infraestructura.persistencia.jpa.UsuarioEntity;

public interface IUsuarioRepositorio extends JpaRepository<UsuarioEntity, Integer> {

}
