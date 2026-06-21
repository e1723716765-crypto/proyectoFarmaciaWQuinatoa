package com.farmacia.wq.infraestructura.persistencia.jpa;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name = "sucursal")
public class SucursalEntity {
	@Id
	private int id;
	private String nombreSucursal;
	private String direccion;
	private String telefono;
	private String ciudad;
	private String provincia;

}
