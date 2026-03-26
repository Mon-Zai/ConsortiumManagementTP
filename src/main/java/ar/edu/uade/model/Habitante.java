package ar.edu.uade.model;

import jakarta.persistence.*;
@Entity
@Table(name="duenios")
public class Habitante {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "identificador")
    private Unidad unidad;

    @ManyToOne
    @JoinColumn(name = "documento")
    private Persona persona;
}
