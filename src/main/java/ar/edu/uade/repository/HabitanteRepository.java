package ar.edu.uade.repository;


import ar.edu.uade.model.Habitante;
import ar.edu.uade.model.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HabitanteRepository extends JpaRepository<Habitante,Integer> {

    boolean existsByPersona(Persona persona);


}
