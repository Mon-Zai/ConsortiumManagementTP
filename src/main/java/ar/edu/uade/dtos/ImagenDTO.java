package ar.edu.uade.dtos;


import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class ImagenDTO {
    private String direccion;
    private String tipo;
    private String reclamoCodigo;
}
