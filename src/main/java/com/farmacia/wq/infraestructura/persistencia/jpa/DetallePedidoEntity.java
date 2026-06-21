package com.farmacia.wq.infraestructura.persistencia.jpa;

import java.math.BigDecimal;




import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "detallePedido")
public class DetallePedidoEntity {
	@Id 
	private  int id;
    private int idPedido;
    private int idProducto;
    private Integer cantidad;
    private  BigDecimal precioUnitario;
    private  BigDecimal subtotal;

}
