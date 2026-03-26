package ar.edu.uade.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import ar.edu.uade.model.Edificio;

import java.util.List;
import java.util.Optional;

@Repository
public interface EdificioRepository extends JpaRepository<Edificio, Integer> {
    @Query("SELECT e FROM Edificio e JOIN e.unidades u JOIN u.duenios d WHERE d.documento = :documento AND e.codigo = :codigo")
    List<Edificio> findEdificiosByDuenioDocumentoAndCodigoEdificio(@Param("documento") String documento, @Param("codigo") int codigo);
    @Query("SELECT e FROM Edificio e JOIN e.unidades u JOIN u.inquilinos i WHERE i.documento = :documento AND e.codigo = :codigo")
    List<Edificio> findEdificiosByInquilinoDocumentoAndCodigoEdificio(@Param("documento") String documento, @Param("codigo") int codigo);
    Optional<Edificio> findByNombreAndDireccion(String nombre, String direccion);


}

