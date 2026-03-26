package ar.edu.uade.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ar.edu.uade.model.TipoReclamo;

@Repository
public interface TipoReclamoRepository extends JpaRepository<TipoReclamo, Integer> {
	Optional<TipoReclamo> findByDescripcion(String descripcion);
}
