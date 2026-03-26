package ar.edu.uade.daos;

import java.util.List;
import java.util.Optional;

import ar.edu.uade.repository.TipoReclamoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import ar.edu.uade.model.TipoReclamo;
@Component
public class TipoReclamoDAO {
	@Autowired
    TipoReclamoRepository tipoReclamoRepository;
	
	public List<TipoReclamo> getAllTiposReclamo(){
		return tipoReclamoRepository.findAll();
	}
	
	public Optional<TipoReclamo> getTipoReclamoByID(int idTipoReclamo) {
		return tipoReclamoRepository.findById(idTipoReclamo);
	}
	
	public Optional<TipoReclamo> getTipoReclamoByDescripcion(String descripcion) {
		return tipoReclamoRepository.findByDescripcion(descripcion);
	}
	
	public void saveTipoReclamo(TipoReclamo tipoReclamo) {
	    tipoReclamoRepository.save(tipoReclamo);
	}

	public void deleteAllTipoReclamos(TipoReclamo tipoReclamo) {
	    tipoReclamoRepository.deleteAll();
	}

	public void deleteTipoReclamo(TipoReclamo tipoReclamo) {
	    tipoReclamoRepository.delete(tipoReclamo);
	}

	public void updateTipoReclamoByID(int idTipoReclamo, TipoReclamo tipoReclamoNuevo) {
	    
	    Optional<TipoReclamo> tipoReclamoOptional = tipoReclamoRepository.findById(idTipoReclamo);

	    if (tipoReclamoOptional.isPresent()) {
	        TipoReclamo tipoReclamo = tipoReclamoOptional.get();
	        tipoReclamo.update(tipoReclamoNuevo);
	        tipoReclamoRepository.save(tipoReclamo);
	    }
	}

}
