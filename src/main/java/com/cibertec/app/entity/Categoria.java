package com.cibertec.app.entity;

import java.io.Serializable;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "categorias")
public class Categoria implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name = "idcate", length = 10)
	private String id;
	
	@Column(name = "descripcion", length = 30)
	private String descripcion;
}