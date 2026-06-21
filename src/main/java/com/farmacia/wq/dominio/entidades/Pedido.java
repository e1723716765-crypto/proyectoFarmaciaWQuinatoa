package com.farmacia.wq.dominio.entidades;

import java.math.BigDecimal;
import java.time.LocalDateTime;


public final class Pedido {
	private int id;
    private int idCliente;
    private int idUsuarioCreador;
    private LocalDateTime fechaPedido;
    private String estadoPedido; // solicitado | aprobado | en preparación | en distribución | entregado | cancelado
    private String tipoEntrega; // domicilio | recoger en sucursal
    private String direccionEntrega;
    private BigDecimal totalPedido;
  
	
    public Pedido(int id, int idCliente, int idUsuarioCreador, LocalDateTime fechaPedido, String estadoPedido,
			String tipoEntrega, String direccionEntrega, BigDecimal totalPedido) {
		
		this.id = id;
		this.idCliente = idCliente;
		this.idUsuarioCreador = idUsuarioCreador;
		this.fechaPedido = fechaPedido;
		this.estadoPedido = estadoPedido;
		this.tipoEntrega = tipoEntrega;
		this.direccionEntrega = direccionEntrega;
		this.totalPedido = totalPedido;
		
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(int idCliente) {
		this.idCliente = idCliente;
	}

	public int getIdUsuarioCreador() {
		return idUsuarioCreador;
	}

	public void setIdUsuarioCreador(int idUsuarioCreador) {
		this.idUsuarioCreador = idUsuarioCreador;
	}

	public LocalDateTime getFechaPedido() {
		return fechaPedido;
	}

	public void setFechaPedido(LocalDateTime fechaPedido) {
		this.fechaPedido = fechaPedido;
	}

	public String getEstadoPedido() {
		return estadoPedido;
	}

	public void setEstadoPedido(String estadoPedido) {
		this.estadoPedido = estadoPedido;
	}

	public String getTipoEntrega() {
		return tipoEntrega;
	}

	public void setTipoEntrega(String tipoEntrega) {
		this.tipoEntrega = tipoEntrega;
	}

	public String getDireccionEntrega() {
		return direccionEntrega;
	}

	public void setDireccionEntrega(String direccionEntrega) {
		this.direccionEntrega = direccionEntrega;
	}

	public BigDecimal getTotalPedido() {
		return totalPedido;
	}

	public void setTotalPedido(BigDecimal totalPedido) {
		this.totalPedido = totalPedido;
	}

	
	
    
	
    
    
}
