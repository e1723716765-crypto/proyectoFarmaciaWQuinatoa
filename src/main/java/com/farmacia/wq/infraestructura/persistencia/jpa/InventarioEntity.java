package com.farmacia.wq.infraestructura.persistencia.jpa;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name = "inventario")
public class InventarioEntity {
	@Id
	private  int id;
	private  int idSucursal;
	private  int idProducto;
	private  LocalDate fechaVencimiento;
	private  Integer cantidadActual;
	private  BigDecimal costoUnitario;
	private  LocalDateTime fechaUtimaActualizacion;
}
