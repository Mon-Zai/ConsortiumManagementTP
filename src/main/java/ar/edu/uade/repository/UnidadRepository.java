package ar.edu.uade.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import ar.edu.uade.model.Edificio;
import ar.edu.uade.model.Unidad;

@Repository
public interface UnidadRepository extends JpaRepository<Unidad, Integer> {
	Optional<Unidad> findByPisoAndNumeroAndEdificio(String piso, String numero, Edificio edificio);

	@Query("SELECT u FROM Unidad u JOIN u.duenios d WHERE d.documento = :documento")
	List<Unidad> findUnidadesByDuenioDocumento(@Param("documento") String documento);
	@Query("SELECT u FROM Unidad u JOIN u.inquilinos d WHERE d.documento = :documento")
	List<Unidad> findUnidadesByInquilinoDocumento(@Param("documento") String documento);
	@Query("SELECT u FROM Unidad u JOIN u.habitantes d WHERE d.documento = :documento")
	List<Unidad> findUnidadesByHabitanteDocumento(@Param("documento") String documento);

}
