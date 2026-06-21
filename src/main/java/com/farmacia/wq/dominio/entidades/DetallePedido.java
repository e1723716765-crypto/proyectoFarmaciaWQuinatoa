package com.farmacia.wq.dominio.entidades;

import java.math.BigDecimal;

public final class DetallePedido {
	private  int id;
    private int idPedido;
    private int idProducto;
    private Integer cantidad;
    private  BigDecimal precioUnitario;
    private  BigDecimal subtotal;
	
    public DetallePedido(int id, int idPedido, int idProducto, Integer cantidad, BigDecimal precioUnitario,
			BigDecimal subtotal) {
		
		this.id = id;
		this.idPedido = idPedido;
		this.idProducto = idProducto;
		this.cantidad = cantidad;
		this.precioUnitario = precioUnitario;
		this.subtotal = subtotal;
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

	public int getIdProducto() {
		return idProducto;
	}

	public void setIdProducto(int idProducto) {
		this.idProducto = idProducto;
	}

	public Integer getCantidad() {
		return cantidad;
	}

	public void setCantidad(Integer cantidad) {
		this.cantidad = cantidad;
	}

	public BigDecimal getPrecioUnitario() {
		return precioUnitario;
	}

	public void setPrecioUnitario(BigDecimal precioUnitario) {
		this.precioUnitario = precioUnitario;
	}

	public BigDecimal getSubtotal() {
		return subtotal;
	}

	public void setSubtotal(BigDecimal subtotal) {
		this.subtotal = subtotal;
	}
	
    
    
    
    
    

}
