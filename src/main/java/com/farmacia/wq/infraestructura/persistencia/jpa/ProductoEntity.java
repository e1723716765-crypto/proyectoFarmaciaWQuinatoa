package com.farmacia.wq.infraestructura.persistencia.jpa;

import java.math.BigDecimal;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name="producto")
public class ProductoEntity {
	@Id
	private int id;
	private String codigoProducto;
	private String nombreProducto;
	private String descripcion;
	private BigDecimal precioCompra;
	private BigDecimal precioVenta;
	private int idCategoria;
	private int idProovedor;

}
