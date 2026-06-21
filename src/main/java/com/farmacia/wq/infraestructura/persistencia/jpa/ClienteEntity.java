package com.farmacia.wq.infraestructura.persistencia.jpa;

import java.time.LocalDate;
import jakarta.persistence.Entity;

import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name = "cliente")
public class ClienteEntity {
	@Id
	private int id;
    private  String tipoIdentificacion;
    private  String numeroIdentificacion;
    private  String nombreCliente;
    private  String direccion;
    private  String telefono;
    private  String correo;
    private  LocalDate fechaRegistro;
    private int idCategoria;

}
