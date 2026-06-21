package com.farmacia.wq.dominio.entidades;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public final class Inventario {
	private  int id;
	private  int idSucursal;
	private  int idProducto;
	private  LocalDate fechaVencimiento;
	private  Integer cantidadActual;
	private  BigDecimal costoUnitario;
	private  LocalDateTime fechaUtimaActualizacion;
	
	public Inventario(int id, int idSucursal, int idProducto, LocalDate fechaVencimiento, Integer cantidadActual,
			BigDecimal costoUnitario, LocalDateTime fechaUtimaActualizacion) {
		
		this.id = id;
		this.idSucursal = idSucursal;
		this.idProducto = idProducto;
		this.fechaVencimiento = fechaVencimiento;
		this.cantidadActual = cantidadActual;
		this.costoUnitario = costoUnitario;
		this.fechaUtimaActualizacion = fechaUtimaActualizacion;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getIdSucursal() {
		return idSucursal;
	}

	public void setIdSucursal(int idSucursal) {
		this.idSucursal = idSucursal;
	}

	public int getIdProducto() {
		return idProducto;
	}

	public void setIdProducto(int idProducto) {
		this.idProducto = idProducto;
	}

	public LocalDate getFechaVencimiento() {
		return fechaVencimiento;
	}

	public void setFechaVencimiento(LocalDate fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}

	public Integer getCantidadActual() {
		return cantidadActual;
	}

	public void setCantidadActual(Integer cantidadActual) {
		this.cantidadActual = cantidadActual;
	}

	public BigDecimal getCostoUnitario() {
		return costoUnitario;
	}

	public void setCostoUnitario(BigDecimal costoUnitario) {
		this.costoUnitario = costoUnitario;
	}

	public LocalDateTime getFechaUtimaActualizacion() {
		return fechaUtimaActualizacion;
	}

	public void setFechaUtimaActualizacion(LocalDateTime fechaUtimaActualizacion) {
		this.fechaUtimaActualizacion = fechaUtimaActualizacion;
	}
	
	
	
	
	
	
	

}
