package ar.edu.uade.repository;

import ar.edu.uade.model.Duenio;
import ar.edu.uade.model.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DuenioRepository extends JpaRepository<Duenio,Integer> {

    boolean existsByPersona(Persona persona);


}
