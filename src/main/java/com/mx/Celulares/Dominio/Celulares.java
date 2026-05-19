package com.mx.Celulares.Dominio;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
//Esta anotacion indica que la clase sera una entidad de persistencia,
//por lo tanto sera mapeada a una tabla dentro de la bd y cada objeto instanciado
//sera un registro en la tabla
@Table(name = "CelularesDB")//Esta anotacion especifica el nombre que tendra la tabla dentro de la bd
public class Celulares {
	@Id//Define la primary key PK
	@Column(name  ="ID_CELULAR")
	private Integer id;
	@Column(name  ="MARCA")
	private String marca;
	@Column(name  ="MODELO")
	private String modelo;
	@Column(name  ="PRECIO")
	private Double precio;
	@Column(name  ="COLOR")
	private String color;
	
	public Celulares(Integer id, String marca, String modelo, Double precio, String color) {

		this.id = id;
		this.marca = marca;
		this.modelo = modelo;
		this.precio = precio;
		this.color = color;
	}

	@Override
	public String toString() {
		return "Celulares [id=" + id + ", marca=" + marca + ", modelo=" + modelo + ", precio=" + precio + ", color="
				+ color + "]";
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public Double getPrecio() {
		return precio;
	}

	public void setPrecio(Double precio) {
		this.precio = precio;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}
	
	
	
	

}
