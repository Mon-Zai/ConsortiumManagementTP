package ar.edu.uade.model;

import jakarta.persistence.*;

@Entity
@Table(name="duenios")
public class Duenio {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @OneToOne
    @JoinColumn(name = "identificador")
    private Unidad unidad;

    @ManyToOne
    @JoinColumn(name = "documento")
    private Persona persona;

    public Duenio() {

    }

    public int getId() {
        return id;
    }

    public Unidad getUnidad() {
        return unidad;
    }

    public Persona getPersona() {
        return persona;
    }


}
