package ar.edu.uade.views;

import java.util.Objects;

public class PersonaView {
	
	private String documento;
	private String nombre;
	
	public PersonaView() {}

	public PersonaView(String documento, String nombre) {
		this.documento = documento;
		this.nombre = nombre;
	}

	public String getDocumento() {
		return documento;
	}

	public void setDocumento(String documento) {
		this.documento = documento;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String toString() {
		return documento + " " + nombre;
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		PersonaView other = (PersonaView) obj;
		return Objects.equals(documento,other.documento);
	}
	@Override
	public int hashCode() {
		return Objects.hash(documento);
	}
	
}
