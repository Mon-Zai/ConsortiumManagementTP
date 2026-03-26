package ar.edu.uade.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import ar.edu.uade.model.Imagen;

import java.util.Optional;

@Repository
public interface ImagenRepository extends JpaRepository<Imagen, Integer> {
    @Query("SELECT i FROM Imagen i where i.direccion=:path and i.numero=:idreclamo and i.tipo = :tipo")
    Optional<Imagen> findBypathAndtipoAndidreclamo(String path, String tipo, int idreclamo);
}

