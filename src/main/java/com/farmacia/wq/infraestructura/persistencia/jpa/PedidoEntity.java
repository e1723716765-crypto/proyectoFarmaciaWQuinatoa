package com.farmacia.wq.infraestructura.persistencia.jpa;

import java.math.BigDecimal;
import java.time.LocalDateTime;


import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "pedido")
public class PedidoEntity {
	@Id
	private int id;
    private int idCliente;
    private int idUsuarioCreador;
    private LocalDateTime fechaPedido;
    private String estadoPedido; // solicitado | aprobado | en preparación | en distribución | entregado | cancelado
    private String tipoEntrega; // domicilio | recoger en sucursal
    private String direccionEntrega;
    private BigDecimal totalPedido;
    

}
