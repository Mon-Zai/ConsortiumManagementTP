package ar.edu.uade.model;

import java.util.List;
import java.util.Objects;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import ar.edu.uade.views.PersonaView;
 
@Entity
@Table(name="personas")

public class Persona {

	@Id
	private String documento;
	private String nombre;

	@ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinTable(
            name = "duenios",
            joinColumns = @JoinColumn(name = "documento"),
            inverseJoinColumns = @JoinColumn(name = "identificador")
    )
	private List<Unidad> unidadesDuenios;

	@ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinTable(
            name = "inquilinos",
            joinColumns = @JoinColumn(name = "documento"),
            inverseJoinColumns = @JoinColumn(name = "identificador")
    )
	private List<Unidad> unidadesInquilinos;

	@ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinTable(
            name = "habitantes",
            joinColumns = @JoinColumn(name = "documento"),
            inverseJoinColumns = @JoinColumn(name = "identificador")
    )
	private List<Unidad> unidadesHabitantes;

	//Constructor vacío
	public Persona() {}
	
	public Persona(String documento, String nombre) {
		this.documento = documento;
		this.nombre = nombre;
	}
	
	//Getters
	public String getDocumento() {
		return documento;
	}

	public String getNombre() {
		return nombre;
	}
	
	//Setters
	public void setDocumento(String documento) {
		this.documento = documento;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	@Override
	public String toString() {
		return "Persona [documento=" + documento + ", nombre=" + nombre + ", unidadesDuenios=" + unidadesDuenios
				+ ", unidadesInquilinos=" + unidadesInquilinos + ", unidadesHabitantes=" + unidadesHabitantes + "]";
	}
	
	
	public List<Unidad> getUnidadesDuenios() {
		return unidadesDuenios;
	}

	public void setUnidadesDuenios(List<Unidad> unidadesDuenios) {
		this.unidadesDuenios = unidadesDuenios;
	}

	public List<Unidad> getUnidadesInquilinos() {
		return unidadesInquilinos;
	}

	public void setUnidadesInquilinos(List<Unidad> unidadesInquilinos) {
		this.unidadesInquilinos = unidadesInquilinos;
	}

	public List<Unidad> getUnidadesHabitantes() {
		return unidadesHabitantes;
	}

	public void setUnidadesHabitantes(List<Unidad> unidadesHabitantes) {
		this.unidadesHabitantes = unidadesHabitantes;
	}

	@Override
	public int hashCode() {
		return Objects.hash(documento);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Persona other = (Persona) obj;
		return Objects.equals(documento, other.documento);
	}

	public PersonaView toView() {
		return new PersonaView(documento, nombre);
	}

	public void save() {
		
	}

	public void delete() {
		
	}

	public void update(Persona personaNueva) {
		this.documento = personaNueva.documento;
		this.nombre = personaNueva.nombre;
		this.unidadesDuenios = personaNueva.unidadesDuenios;
		this.unidadesInquilinos = personaNueva.unidadesInquilinos;
		this.unidadesHabitantes = personaNueva.unidadesHabitantes;

	}	
}
