package com.farmacia.wq.infraestructura.persistencia.jpa;


import java.math.BigDecimal;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "categoria")
public class CategoriaEntity  {

	@Id
	private  int id;
	private  String tipoCategoria;
	private  String nombreCategoria;
	private  String descripcion;
	private  Integer rangoFrecuenciaMin;
	private  Integer rangoFrecuenciaMax;
	private  BigDecimal rangoVolumenMin;
	private  BigDecimal rangoVolumenMax;

	
	
}
