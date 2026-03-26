package ar.edu.uade.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import ar.edu.uade.views.TipoReclamoView;

@Entity
@Table(name="tiposreclamo")
public class TipoReclamo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="idtiporeclamo")
	private int idTipoReclamo;
	private String descripcion;
	
	public TipoReclamo() {}
	
	public TipoReclamo(String descripcion) {
		this.descripcion = descripcion;
	}

	public int getIdTipoReclamo() {
		return idTipoReclamo;
	}

	public void setIdTipoReclamo(int idTipoReclamo) {
		this.idTipoReclamo = idTipoReclamo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	@Override
	public String toString() {
		return "TipoReclamo [idTipoReclamo=" + idTipoReclamo + ", descripcion=" + descripcion + "]";
	}

	public void update(TipoReclamo tipoReclamoNuevo) {
		this.descripcion = tipoReclamoNuevo.descripcion;
		
	}

	public TipoReclamoView toView() {
		return new TipoReclamoView(idTipoReclamo, descripcion);
	}
	
	
	
}
