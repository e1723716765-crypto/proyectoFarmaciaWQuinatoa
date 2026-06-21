package com.farmacia.wq.infraestructura.persistencia.jpa;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name = "proveedor")
public class ProveedorEntity {
	@Id
	private int id;
	private String nombreProveedor;
	private String direccion;
	private String telefono;
	private String correo;
	private String representalteLegal;

}
