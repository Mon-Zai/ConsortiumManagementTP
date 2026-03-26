package ar.edu.uade.repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import ar.edu.uade.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReclamoRepository extends JpaRepository<Reclamo, Integer> {
	List<Reclamo> findByUsuario(Persona usuario);
	List<Reclamo> findByEdificio(Edificio edificio);
	List<Reclamo> findByUnidad(Unidad unidad);
	List<Reclamo> findByFechaBetween(LocalDate start, LocalDate end);
	List<Reclamo> findByFechaLessThanEqual(LocalDate end);
	List<Reclamo> findByFechaGreaterThanEqual(LocalDate start);
	List<Reclamo> findByTipoReclamo(TipoReclamo tipoReclamo);
	List<Reclamo> findByEstado(Estado estado);
}
