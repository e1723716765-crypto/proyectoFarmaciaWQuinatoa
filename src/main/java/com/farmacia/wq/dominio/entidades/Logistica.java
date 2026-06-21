package com.farmacia.wq.dominio.entidades;

import java.time.LocalDateTime;

public final class Logistica {
	
	private  int id;
    private int idPedido;
    private int idUsuarioEncargado;
    private String placaVehiculo;
    private LocalDateTime fechaAsignacion;
    private LocalDateTime fechaEntregaEstimada;
    private LocalDateTime fechaEntregaReal;
    private String observaciones;
	
    public Logistica(int id, int idPedido, int idUsuarioEncargado, String placaVehiculo, LocalDateTime fechaAsignacion,
			LocalDateTime fechaEntregaEstimada, LocalDateTime fechaEntregaReal, String observaciones) {
		
		this.id = id;
		this.idPedido = idPedido;
		this.idUsuarioEncargado = idUsuarioEncargado;
		this.placaVehiculo = placaVehiculo;
		this.fechaAsignacion = fechaAsignacion;
		this.fechaEntregaEstimada = fechaEntregaEstimada;
		this.fechaEntregaReal = fechaEntregaReal;
		this.observaciones = observaciones;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getIdPedido() {
		return idPedido;
	}

	public void setIdPedido(int idPedido) {
		this.idPedido = idPedido;
	}

	public int getIdUsuarioEncargado() {
		return idUsuarioEncargado;
	}

	public void setIdUsuarioEncargado(int idUsuarioEncargado) {
		this.idUsuarioEncargado = idUsuarioEncargado;
	}

	public String getPlacaVehiculo() {
		return placaVehiculo;
	}

	public void setPlacaVehiculo(String placaVehiculo) {
		this.placaVehiculo = placaVehiculo;
	}

	public LocalDateTime getFechaAsignacion() {
		return fechaAsignacion;
	}

	public void setFechaAsignacion(LocalDateTime fechaAsignacion) {
		this.fechaAsignacion = fechaAsignacion;
	}

	public LocalDateTime getFechaEntregaEstimada() {
		return fechaEntregaEstimada;
	}

	public void setFechaEntregaEstimada(LocalDateTime fechaEntregaEstimada) {
		this.fechaEntregaEstimada = fechaEntregaEstimada;
	}

	public LocalDateTime getFechaEntregaReal() {
		return fechaEntregaReal;
	}

	public void setFechaEntregaReal(LocalDateTime fechaEntregaReal) {
		this.fechaEntregaReal = fechaEntregaReal;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}
	
   
	
    
	
    
    
	
}
