package com.cibertec.app.entity;

import java.io.Serializable;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter @Setter
@NoArgsConstructor
@Entity
@Table(name = "cliente")
public class Cliente implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idclie")
	private int idClie;
	
	@Column(name = "razon_soc")
	private String razonSoc;
	
	@Column(name = "nombre_ciudad")
	private String nombreCiudad;
	
	@Column(name = "direccion_clie")
	private String direccionClie;

	@Column(name = "telefono")
	private String telefono;
}