package com.farmacia.wq.dominio.entidades;

public final class Usuario {
	
	private int id;
	private String nombreUsuario;
	private String correo;
	private String contrasena;
	private String rol; //Administrador, Vendedor, encargado, distribucion//
	private int idSucursal;
	private String estado; //activo || inactivo//
	private String licenciaConducir;
	private String estadoDisponibilidad; //disponible | asignado| descanso//
	
	public Usuario(int id, String nombreUsuario, String correo, String contrasena, String rol, int idSucursal,
			String estado, String licenciaConducir, String estadoDisponibilidad) {
		
		this.id = id;
		this.nombreUsuario = nombreUsuario;
		this.correo = correo;
		this.contrasena = contrasena;
		this.rol = rol;
		this.idSucursal = idSucursal;
		this.estado = estado;
		this.licenciaConducir = licenciaConducir;
		this.estadoDisponibilidad = estadoDisponibilidad;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombreUsuario() {
		return nombreUsuario;
	}

	public void setNombreUsuario(String nombreUsuario) {
		this.nombreUsuario = nombreUsuario;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public String getContrasena() {
		return contrasena;
	}

	public void setContrasena(String contrasena) {
		this.contrasena = contrasena;
	}

	public String getRol() {
		return rol;
	}

	public void setRol(String rol) {
		this.rol = rol;
	}

	public int getIdSucursal() {
		return idSucursal;
	}

	public void setIdSucursal(int idSucursal) {
		this.idSucursal = idSucursal;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getLicenciaConducir() {
		return licenciaConducir;
	}

	public void setLicenciaConducir(String licenciaConducir) {
		this.licenciaConducir = licenciaConducir;
	}

	public String getEstadoDisponibilidad() {
		return estadoDisponibilidad;
	}

	public void setEstadoDisponibilidad(String estadoDisponibilidad) {
		this.estadoDisponibilidad = estadoDisponibilidad;
	}
	
	
	
	
	
	
	

}
