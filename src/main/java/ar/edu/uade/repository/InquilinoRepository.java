package ar.edu.uade.repository;


import ar.edu.uade.model.Inquilino;
import ar.edu.uade.model.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InquilinoRepository extends JpaRepository<Inquilino,Integer> {

    boolean existsByPersona(Persona persona);

}
