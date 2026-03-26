package ar.edu.uade.utils;

import ar.edu.uade.model.Estado;
import ar.edu.uade.model.Reclamo;
import lombok.*;

import java.time.LocalDate;
@Setter
@Getter
@AllArgsConstructor
@ToString
public class ReclamoFilter {
    LocalDate desde;
    LocalDate hasta;
    String estado;
    String tipo;
    String  edificio;
    String documento;
}
