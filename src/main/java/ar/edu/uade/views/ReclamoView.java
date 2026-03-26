package ar.edu.uade.views;

import ar.edu.uade.model.Estado;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;
@Getter
@Setter
@ToString
public class ReclamoView {

	private int nroReclamo;
	private PersonaView usuario;
	private EdificioView edificio;
	private String ubicacion;
	private String descripcion;
	private UnidadView unidad;
	private TipoReclamoView tipoReclamo;
	private Estado estado;
	private List<ImagenView> imagenes;
	
	public ReclamoView() {}

	public ReclamoView(int nroReclamo, PersonaView usuario, EdificioView edificio, String ubicacion, String descripcion,
			UnidadView unidad, TipoReclamoView tipoReclamo, Estado estado, List<ImagenView> imagenes) {
		super();
		this.nroReclamo = nroReclamo;
		this.usuario = usuario;
		this.edificio = edificio;
		this.ubicacion = ubicacion;
		this.descripcion = descripcion;
		this.unidad = unidad;
		this.tipoReclamo = tipoReclamo;
		this.estado = estado;
		this.imagenes = imagenes;
	}

	
}
