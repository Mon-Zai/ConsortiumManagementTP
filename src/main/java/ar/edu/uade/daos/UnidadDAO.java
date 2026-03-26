package ar.edu.uade.daos;

import java.util.List;
import java.util.Optional;

import ar.edu.uade.repository.UnidadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import ar.edu.uade.model.Edificio;
import ar.edu.uade.model.Unidad;
@Component
public class UnidadDAO {
	@Autowired
    UnidadRepository unidadRepository;

	
	public List<Unidad> getAllUnidades(){
		return unidadRepository.findAll();
	}
	
	public Optional<Unidad> getUnidadByID(int id) {
		return unidadRepository.findById(id);
	}
	public Optional<Unidad>  getUnidadPorAtributos(String piso, String numero,Edificio edificio){
		return unidadRepository.findByPisoAndNumeroAndEdificio(piso, numero, edificio);
	}
	public  List<Unidad> getUnidadByDuenio(String documento){
		return unidadRepository.findUnidadesByDuenioDocumento(documento);
	}
	public List<Unidad> getUnidadByInquilino(String documento)
	{
		return unidadRepository.findUnidadesByInquilinoDocumento(documento);
	}
	public List<Unidad> getUnidadByHabitante(String documento){
		return unidadRepository.findUnidadesByHabitanteDocumento(documento);
	}
	
	public void saveUnidad(Unidad unidad) {
	    unidadRepository.save(unidad);
	}

	public void deleteAllUnidades(Unidad unidad) {
	    unidadRepository.deleteAll();
	}

	public void deleteUnidad(Unidad unidad) {
	    unidadRepository.delete(unidad);
	}

	public void updateUnidadByID(int idUnidad, Unidad unidadNueva) {
	    
	    Optional<Unidad> unidadOptional = unidadRepository.findById(idUnidad);

	    if (unidadOptional.isPresent()) {
	        Unidad unidad = unidadOptional.get();
	        unidad.update(unidadNueva);
	        unidadRepository.save(unidad);
	    }
	}

}
