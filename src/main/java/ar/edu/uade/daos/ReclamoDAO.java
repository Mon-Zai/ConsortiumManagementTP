package ar.edu.uade.daos;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import ar.edu.uade.model.*;
import ar.edu.uade.repository.ReclamoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ReclamoDAO {
	@Autowired
    ReclamoRepository reclamoRepository;

	public List<Reclamo> getAllReclamos(){
		return reclamoRepository.findAll();
	}
	
	public Optional<Reclamo> getReclamoByID(int nroReclamo) {
		return reclamoRepository.findById(nroReclamo);
	}
	
	public void saveReclamo(Reclamo reclamo) {
		reclamoRepository.save(reclamo);
	}
	
	public void deleteAllReclamos(Reclamo reclamo) {
		reclamoRepository.deleteAll();
	}
	
	public void deleteReclamo(Reclamo reclamo) {
		reclamoRepository.delete(reclamo);
	}
	
	public void updateReclamoByID(int nroReclamo, Reclamo reclamoNuevo) {
		
		Optional<Reclamo> ReclamoOptional = reclamoRepository.findById(nroReclamo);

	    if (ReclamoOptional.isPresent()) {
	      Reclamo reclamo = ReclamoOptional.get();
	      reclamo.update(reclamoNuevo);
	      reclamoRepository.save(reclamo);
	    }
	}
	
	public List<Reclamo> findByPersona(Persona usuario){
		return reclamoRepository.findByUsuario(usuario);
	}
	
	public List<Reclamo> findByEdificio(Edificio edificio){
		return reclamoRepository.findByEdificio(edificio);
	}
	
	public List<Reclamo> findByUnidad(Unidad unidad){
		return reclamoRepository.findByUnidad(unidad);
	}
	public List<Reclamo> findByFechaDesde(LocalDate desde)
	{
		return reclamoRepository.findByFechaGreaterThanEqual(desde);
	}
	public List<Reclamo> findByFechaHasta(LocalDate hasta)
	{
		return reclamoRepository.findByFechaLessThanEqual(hasta);
	}
	public List<Reclamo> findByBetweenDates(LocalDate desde, LocalDate hasta)
	{
		return reclamoRepository.findByFechaBetween(desde,hasta);
	}
	public List<Reclamo> findByTipoReclamo(TipoReclamo tipoReclamo)
	{
		return  reclamoRepository.findByTipoReclamo(tipoReclamo);
	}
	public List<Reclamo> findByEstado(Estado estado){
		return reclamoRepository.findByEstado(estado);
	}
	
}
