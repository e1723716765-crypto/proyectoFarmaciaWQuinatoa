package com.farmacia.wq.dominio.entidades;

public final class Proveedor {
	private int id;
	private String nombreProveedor;
	private String direccion;
	private String telefono;
	private String correo;
	private String representalteLegal;
	
	public Proveedor(int id, String nombreProveedor, String direccion, String telefono, String correo,
			String representalteLegal) {
		
		this.id = id;
		this.nombreProveedor = nombreProveedor;
		this.direccion = direccion;
		this.telefono = telefono;
		this.correo = correo;
		this.representalteLegal = representalteLegal;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombreProveedor() {
		return nombreProveedor;
	}

	public void setNombreProveedor(String nombreProveedor) {
		this.nombreProveedor = nombreProveedor;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
	}

	public String getRepresentalteLegal() {
		return representalteLegal;
	}

	public void setRepresentalteLegal(String representalteLegal) {
		this.representalteLegal = representalteLegal;
	}
	
	
	

}
