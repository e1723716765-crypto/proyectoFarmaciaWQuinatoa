package com.farmacia.wq.dominio.entidades;

import java.math.BigDecimal;

public final class Categoria {
	private int  id;
	private  String tipoCategoria;
	private  String nombreCategoria;
	private  String descripcion;
	private  Integer rangoFrecuenciaMin;
	private  Integer rangoFrecuenciaMax;
	private  BigDecimal rangoVolumenMin;
	private  BigDecimal rangoVolumenMax;
	
	public Categoria(int id, String tipoCategoria, String nombreCategoria, String descripcion,
			Integer rangoFrecuenciaMin, Integer rangoFrecuenciaMax, BigDecimal rangoVolumenMin,
			BigDecimal rangoVolumenMax) {
		
		this.id = id;
		this.tipoCategoria = tipoCategoria;
		this.nombreCategoria = nombreCategoria;
		this.descripcion = descripcion;
		this.rangoFrecuenciaMin = rangoFrecuenciaMin;
		this.rangoFrecuenciaMax = rangoFrecuenciaMax;
		this.rangoVolumenMin = rangoVolumenMin;
		this.rangoVolumenMax = rangoVolumenMax;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTipoCategoria() {
		return tipoCategoria;
	}

	public void setTipoCategoria(String tipoCategoria) {
		this.tipoCategoria = tipoCategoria;
	}

	public String getNombreCategoria() {
		return nombreCategoria;
	}

	public void setNombreCategoria(String nombreCategoria) {
		this.nombreCategoria = nombreCategoria;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Integer getRangoFrecuenciaMin() {
		return rangoFrecuenciaMin;
	}

	public void setRangoFrecuenciaMin(Integer rangoFrecuenciaMin) {
		this.rangoFrecuenciaMin = rangoFrecuenciaMin;
	}

	public Integer getRangoFrecuenciaMax() {
		return rangoFrecuenciaMax;
	}

	public void setRangoFrecuenciaMax(Integer rangoFrecuenciaMax) {
		this.rangoFrecuenciaMax = rangoFrecuenciaMax;
	}

	public BigDecimal getRangoVolumenMin() {
		return rangoVolumenMin;
	}

	public void setRangoVolumenMin(BigDecimal rangoVolumenMin) {
		this.rangoVolumenMin = rangoVolumenMin;
	}

	public BigDecimal getRangoVolumenMax() {
		return rangoVolumenMax;
	}

	public void setRangoVolumenMax(BigDecimal rangoVolumenMax) {
		this.rangoVolumenMax = rangoVolumenMax;
	}
	
	
	
}
