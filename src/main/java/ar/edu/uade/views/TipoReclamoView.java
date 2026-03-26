package ar.edu.uade.views;

public class TipoReclamoView {

	private int idTipoReclamo;
	private String descripcion;
	
	public TipoReclamoView() {}

	public TipoReclamoView(int idTipoReclamo, String descripcion) {
		this.idTipoReclamo = idTipoReclamo;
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
		return "TipoReclamoView [idTipoReclamo=" + idTipoReclamo + ", descripcion=" + descripcion + "]";
	}
	
	
	
}
