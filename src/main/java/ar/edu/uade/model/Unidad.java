package ar.edu.uade.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import ar.edu.uade.exceptions.UnidadException;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import ar.edu.uade.views.EdificioView;
import ar.edu.uade.views.UnidadView;

@Entity
@Table(name="unidades")

public class Unidad {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="identificador")
	private int id;
	private String piso;
	private String numero;
	private boolean habitado;
	@ManyToOne
	@JoinColumn(name="codigoedificio")
	private Edificio edificio;
	
	@ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "duenios",
            joinColumns = @JoinColumn(name = "identificador"),
            inverseJoinColumns = @JoinColumn(name = "documento")
    )
	private List<Persona> duenios;

	@ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "inquilinos",
            joinColumns = @JoinColumn(name = "identificador"),
            inverseJoinColumns = @JoinColumn(name = "documento")
    )
	private List<Persona> inquilinos;

	@ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "habitantes",
            joinColumns = @JoinColumn(name = "identificador"),
            inverseJoinColumns = @JoinColumn(name = "documento")
    )
	private List<Persona> habitantes;

	public Unidad() {
		if(duenios==null){
			this.duenios = new ArrayList<Persona>();
		}
		if(inquilinos==null)
		{
			this.inquilinos = new ArrayList<Persona>();
		}
		if(habitantes==null)
		{
			this.habitantes= new ArrayList<Persona>();
		}
	}

	
	public Unidad( String piso, String numero, Edificio edificio) {
		//this.id = id;
		this.piso = piso;
		this.numero = numero;
		this.habitado = false;
		this.edificio = edificio;
		this.duenios = new ArrayList<Persona>();
		this.inquilinos = new ArrayList<Persona>();
	}

	public void transferir(Persona nuevoDuenio) {
		duenios = new ArrayList<Persona>();
		duenios.add(nuevoDuenio);
	}
	
	public void agregarDuenio(Persona duenio) {
		duenios.add(duenio);
	}
	
	public void alquilar(Persona inquilino) throws UnidadException {
		if(!this.habitado) {
			this.habitado = true;
			inquilinos = new ArrayList<Persona>();
			inquilinos.add(inquilino);
		}
		else
			throw new UnidadException("La unidad esta ocupada");
	}

	public void agregarInquilino(Persona inquilino) {
		inquilinos.add(inquilino);
	}
	
	public boolean estaHabitado() {
		return habitado;
	}
	
	public void liberar() {
		this.inquilinos = new ArrayList<Persona>();
		this.habitado = false;
	}
	
	public void habitar() throws UnidadException {
		if(this.habitado)
			throw new UnidadException("La unidad ya esta habitada");
		else
			this.habitado = true;
	}
	public void borrarDuenio(Persona persona)
	{
		this.duenios.remove(persona);
	}
	public void borrarInquilino(Persona persona)
	{
		this.inquilinos.remove(persona);
	}
	//Getters y Setters
	public int getId() {
		return id;
	}

	public String getPiso() {
		return piso;
	}

	public String getNumero() {
		return numero;
	}

	
	public Edificio getEdificio() {
		return edificio;
	}

	public List<Persona> getDuenios() {
		return duenios;
	}

	public List<Persona> getInquilinos() {
		return inquilinos;
	}
	public  List<Persona> getHabitantes(){return habitantes;}

	public void setId(int id) {
		this.id = id;
	}

	public void setPiso(String piso) {
		this.piso = piso;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public void setHabitado(boolean habitado) {
		this.habitado = habitado;
	}

	public void setEdificio(Edificio edificio) {
		this.edificio = edificio;
	}
	
	public void setDuenios(List<Persona> duenios) {
		this.duenios = duenios;
	}

	public void setInquilinos(List<Persona> inquilinos) {
		this.inquilinos = inquilinos;
	}

	public UnidadView toView() {
		EdificioView auxEdificio = edificio.toView();
		return new UnidadView(id, piso, numero, habitado, auxEdificio);
	}
	
	public String toString() {
		return this.id + " Piso: " + this.piso + " Número: " + this.numero +
				" Está habitado: " + this.habitado + " Edificio: " + this.edificio +
				" Dueños: " + 0 + " Inquilinos: " + 0;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Unidad other = (Unidad) obj;
		return id == other.id;
	}
	@Override
	public int hashCode() {
		return Objects.hash(id);
	}


	public void update(Unidad unidadNueva) {
		this.piso = unidadNueva.piso;
		this.numero = unidadNueva.numero;
		this.habitado = unidadNueva.habitado;
		this.edificio = unidadNueva.edificio;
		this.duenios = unidadNueva.duenios;
		this.inquilinos = unidadNueva.inquilinos;
		this.habitantes = unidadNueva.habitantes;
	}
	
	
}
