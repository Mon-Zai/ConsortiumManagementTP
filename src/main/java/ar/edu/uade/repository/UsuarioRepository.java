package ar.edu.uade.repository;

import ar.edu.uade.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario,Integer> {

    @Query("SELECT u FROM Usuario u WHERE u.persona.documento = :documento")
    Optional<Usuario> findByDocumento(@Param("documento") String documento);
}
