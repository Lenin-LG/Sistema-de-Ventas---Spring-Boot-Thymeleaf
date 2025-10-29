package com.cibertec.app.entity;

import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Entity
@Table(name = "producto")
public class Producto implements Serializable{

	private static final long serialVersionUID = 1L;
	
	@Id
	@Column(name = "idproducto")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idProd;
	
	@Column(name = "codigo")
	private String codigo;
	
	@Column(name = "descripcion")
	private String descripcion;
		
	@Column(name = "precio_compra")
	private BigDecimal precioCompra;
	
	@Column(name = "precio_venta")
	private BigDecimal precioVenta;
	
	@Column(name = "stock")
	private int stock;

	@ManyToOne
	@JoinColumn(name= "idcate")
	private Categoria categoria;
	
	public Producto(String codigo) {
		this.codigo = codigo;
	}
	    
	public void restarExistencia(int stock) {
	    this.stock -= stock;
	}
	    
	public boolean sinExistencia() {
	    return this.stock <= 0;
	}
}