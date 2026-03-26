package ar.edu.uade.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import ar.edu.uade.views.ImagenView;

@Entity
@Table(name="imagenes")
public class Imagen {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int numero;
	@Column(name="path")
	private String direccion;
	private String tipo;
	@ManyToOne
	@JoinColumn(name="idreclamo")
	private Reclamo reclamo;
	
	public Imagen() {}
	
	public Imagen(String direccion, String tipo,Reclamo reclamo) {
		this.direccion = direccion;
		this.tipo = tipo;
		this.reclamo=reclamo;
	}

	public int getNumero() {
		return numero;
	}

	public void setNumero(int numero) {
		this.numero = numero;
	}

	public String getDireccion() {
		return direccion;
	}

	public Reclamo getReclamo(){return this.reclamo;}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public void save(int numeroReclamo) {
		
	}

	@Override
	public String toString() {
		return "Imagen [numero=" + numero + ", direccion=" + direccion + ", tipo=" + tipo + ", reclamo=" + reclamo.getNroReclamo()
				+ "]";
	}

	public void update(Imagen imagenNueva) {
		this.direccion = imagenNueva.direccion;
		this.tipo = imagenNueva.tipo;
		this.reclamo = imagenNueva.reclamo;
	}

	//¿Se agrega ReclamoView cuando estoy escribiendo ese método?¿Bucle?
	public ImagenView toView() {
		return new ImagenView (numero, direccion, tipo);
	}
	
	

}
