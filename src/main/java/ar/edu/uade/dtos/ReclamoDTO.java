package ar.edu.uade.dtos;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class ReclamoDTO {
    private int codigo;
    private String piso;
    private String numero;
    private String documento;
    private String ubicacion;
    private String descripcion;
    private String descripcionTipoReclamo;

}