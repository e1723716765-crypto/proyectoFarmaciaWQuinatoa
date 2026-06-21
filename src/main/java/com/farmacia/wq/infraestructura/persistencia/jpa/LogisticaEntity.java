package com.farmacia.wq.infraestructura.persistencia.jpa;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "logistica")
public class LogisticaEntity {
	@Id
	private  int id;
    private int idPedido;
    private int idUsuarioEncargado;
    private String placaVehiculo;
    private LocalDateTime fechaAsignacion;
    private LocalDateTime fechaEntregaEstimada;
    private LocalDateTime fechaEntregaReal;
    private String observaciones;
}
