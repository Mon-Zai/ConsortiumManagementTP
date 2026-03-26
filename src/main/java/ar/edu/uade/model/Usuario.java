package ar.edu.uade.model;

import ar.edu.uade.views.UsuarioView;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "usuario")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idUsuario")
    private int idLogin;
    @OneToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinColumn(name = "documento", nullable = true)
    private Persona persona;
    private String password;
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "usuario_rol", joinColumns = @JoinColumn(name = "user_id"))
    @Enumerated(EnumType.STRING)
    private Set<Rol> roles;

    public Usuario() {
    }

    public Usuario(Persona persona, String password) {
        this.persona = persona;
        this.password = password;
        this.roles = new HashSet<>();
    }

    public int getIdLogin() {
        return idLogin;
    }

    public Persona getPersona() {
        return persona;
    }

    public String getPassword() {
        return password;
    }

    public Set<Rol> getRoles() {
        return roles;
    }

    public void setPersona(Persona persona) {
        this.persona = persona;
    }
    public void setPassword(String password) {
        this.password = password;
    }

    public void setRoles(Set<Rol> roles) {
        this.roles = roles;
    }
    public void addRol(Rol rol)
    {
        roles.add(rol);
    }

    public UsuarioView toView()
    {
        return new UsuarioView(persona.getDocumento(),password,roles.toString());
    }
}
