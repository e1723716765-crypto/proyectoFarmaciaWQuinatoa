package com.farmacia.wq.dominio.entidades;

import java.math.BigDecimal;

public final class Producto {
	private int id;
	private String codigoProducto;
	private String nombreProducto;
	private String descripcion;
	private BigDecimal precioCompra;
	private BigDecimal precioVenta;
	private int idCategoria;
	private int idProovedor;
	
	public Producto(int id, String codigoProducto, String nombreProducto, String descripcion, BigDecimal precioCompra,
			BigDecimal precioVenta, int idCategoria, int idProovedor) {
		
		this.id = id;
		this.codigoProducto = codigoProducto;
		this.nombreProducto = nombreProducto;
		this.descripcion = descripcion;
		this.precioCompra = precioCompra;
		this.precioVenta = precioVenta;
		this.idCategoria = idCategoria;
		this.idProovedor = idProovedor;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCodigoProducto() {
		return codigoProducto;
	}

	public void setCodigoProducto(String codigoProducto) {
		this.codigoProducto = codigoProducto;
	}

	public String getNombreProducto() {
		return nombreProducto;
	}

	public void setNombreProducto(String nombreProducto) {
		this.nombreProducto = nombreProducto;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public BigDecimal getPrecioCompra() {
		return precioCompra;
	}

	public void setPrecioCompra(BigDecimal precioCompra) {
		this.precioCompra = precioCompra;
	}

	public BigDecimal getPrecioVenta() {
		return precioVenta;
	}

	public void setPrecioVenta(BigDecimal precioVenta) {
		this.precioVenta = precioVenta;
	}

	public int getIdCategoria() {
		return idCategoria;
	}

	public void setIdCategoria(int idCategoria) {
		this.idCategoria = idCategoria;
	}

	public int getIdProovedor() {
		return idProovedor;
	}

	public void setIdProovedor(int idProovedor) {
		this.idProovedor = idProovedor;
	}
	
	
	

}
