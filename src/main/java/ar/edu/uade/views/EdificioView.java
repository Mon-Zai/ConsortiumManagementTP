package ar.edu.uade.views;

import java.util.Objects;

public class EdificioView {

	private int codigo;
	private String nombre;
	private String direccion;
	
	public EdificioView () {}
	
	public EdificioView(int codigo, String nombre, String direccion) {
		this.codigo = codigo;
		this.nombre = nombre;
		this.direccion = direccion;
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	
	public String toString() {
		return codigo + " " + nombre; 
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		EdificioView other = (EdificioView) obj;
		return Objects.equals(codigo,other.codigo);
	}
	@Override
	public int hashCode() {
		return Objects.hash(codigo);
	}

}
