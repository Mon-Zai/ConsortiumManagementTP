package ar.edu.uade.views;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class ImagenView {
	
	private int numero;
	private String direccion;
	private String tipo;
	
	public ImagenView() {}

	public ImagenView(int numero, String direccion, String tipo) {
		this.numero = numero;
		this.direccion = direccion;
		this.tipo = tipo;
	}


}
