package ar.edu.uade.dtos;

import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class UnidadDTO {
    private int id;
    private String piso;
    private String numero;
    private boolean habitado;
    private int codigoEdificio;
}