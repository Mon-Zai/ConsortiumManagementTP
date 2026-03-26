package ar.edu.uade.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.persistence.*;
import ar.edu.uade.views.EdificioView;
import ar.edu.uade.views.ImagenView;
import ar.edu.uade.views.PersonaView;
import ar.edu.uade.views.ReclamoView;
import ar.edu.uade.views.TipoReclamoView;
import ar.edu.uade.views.UnidadView;

@Entity
@Table(name="reclamos")
public class Reclamo {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="idreclamo")
	private int nroReclamo;
	@ManyToOne
	@JoinColumn(name="documento")
	private Persona usuario;
	@ManyToOne
	@JoinColumn(name="codigo")
	private Edificio edificio;
	private String ubicacion;
	private String descripcion;
	@ManyToOne
	@JoinColumn(name="identificador")
	private Unidad unidad;
	@ManyToOne
	@JoinColumn(name="idtiporeclamo")
	private TipoReclamo tipoReclamo;
	@Enumerated(EnumType.STRING)
	private Estado estado;
	private LocalDate fecha;
	@OneToMany(mappedBy = "reclamo", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Imagen> imagenes;
	
	public Reclamo() {}
	
	public Reclamo(Persona usuario, Edificio edificio, String ubicacion, String descripcion, Unidad unidad,TipoReclamo tipoReclamo) {
		this.usuario = usuario;
		this.edificio = edificio;
		this.ubicacion = ubicacion;
		this.descripcion = descripcion;
		this.unidad = unidad;
		this.estado = Estado.NUEVO;
		this.tipoReclamo= tipoReclamo;
		this.fecha = LocalDate.now();
		imagenes = new ArrayList<Imagen>();
	}

	public void agregarImagen(Imagen imagen) {
		imagenes.add(imagen);
		imagen.save(nroReclamo);
	}
	
	public int getNroReclamo() {
		return nroReclamo;
	}

	public void setNroReclamo(int nroReclamo) {
		this.nroReclamo = nroReclamo;
	}

	public void setUsuario(Persona usuario) {
		this.usuario = usuario;
	}

	public void setEdificio(Edificio edificio) {
		this.edificio = edificio;
	}

	public void setUbicacion(String ubicacion) {
		this.ubicacion = ubicacion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public void setUnidad(Unidad unidad) {
		this.unidad = unidad;
	}

	public void setTipoReclamo(TipoReclamo tipoReclamo) {
		this.tipoReclamo = tipoReclamo;
	}

	public void setEstado(Estado estado) {
		this.estado = estado;
	}

	public void setImagenes(List<Imagen> imagenes) {
		this.imagenes = imagenes;
	}

	public void setnroReclamo(int nroReclamo) {
		this.nroReclamo = nroReclamo;
	}

	public Persona getUsuario() {
		return usuario;
	}

	public Edificio getEdificio() {
		return edificio;
	}

	public String getUbicacion() {
		return ubicacion;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public Unidad getUnidad() {
		return unidad;
	}
	
	public TipoReclamo getTipoReclamo() {
		return tipoReclamo;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public Estado getEstado() {
		return estado;
	}
	
	public List<Imagen> getImagenes(){
		return this.imagenes;
	}
	
	public void cambiarEstado(Estado estado) {
		this.estado = estado;
	}

	public void update(Reclamo nvoReclamo) {
		this.usuario = nvoReclamo.usuario;
		this.edificio = nvoReclamo.edificio;
		this.ubicacion = nvoReclamo.ubicacion;
		this.descripcion = nvoReclamo.descripcion;
		this.unidad = nvoReclamo.unidad;
		this.tipoReclamo = nvoReclamo.tipoReclamo;
		this.estado = nvoReclamo.estado;
		this.imagenes = nvoReclamo.imagenes;
	}

	@Override
	public String toString() {
		return "Reclamo [nroReclamo=" + nroReclamo + ", usuario=" + usuario + ", edificio=" + edificio + ", ubicacion="
				+ ubicacion + ", descripcion=" + descripcion + ", unidad=" + unidad + ", tipoReclamo=" + tipoReclamo
				+ ", estado=" + estado + ", imagenes=" + imagenes + "]";
	}

	public ReclamoView toView() {
		PersonaView auxPersona = usuario.toView();
		EdificioView auxEdificio = edificio.toView();
		UnidadView auxUnidad = unidad.toView();
		TipoReclamoView auxTipoReclamo = tipoReclamo.toView();
		
		//Listas de imágenesView
		List<ImagenView> auxImagenes = new ArrayList<>();

        // Recorrer cada imagen en la lista de imágenes
        for (Imagen imagen : imagenes) {
            // Aplicar el método toView() y agregar el resultado a la nueva lista
            ImagenView imagenView = imagen.toView();
            auxImagenes.add(imagenView);
        }

		return new ReclamoView(nroReclamo, auxPersona, auxEdificio, ubicacion, descripcion, auxUnidad, auxTipoReclamo, estado, auxImagenes);
	}
	
	
}
