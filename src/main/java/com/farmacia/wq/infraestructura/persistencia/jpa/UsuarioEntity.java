package com.farmacia.wq.infraestructura.persistencia.jpa;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name = "usuario")
public class UsuarioEntity {
	@Id
	private int id;
	private String nombreUsuario;
	private String correo;
	private String contrasena;
	private String rol; //Administrador, Vendedor, encargado, distribucion//
	private int idSucursal;
	private String estado; //activo || inactivo//
	private String licenciaConducir;
	private String estadoDisponibilidad; 
}
