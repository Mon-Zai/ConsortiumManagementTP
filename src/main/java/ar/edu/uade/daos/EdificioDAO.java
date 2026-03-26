package ar.edu.uade.daos;

import java.util.List;
import java.util.Optional;

import ar.edu.uade.repository.EdificioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import ar.edu.uade.model.Edificio;
@Component
public class EdificioDAO {

	@Autowired
	EdificioRepository edificioRepository;

	public List<Edificio> getAllEdificios(){
		return edificioRepository.findAll();
	}
	
	public Optional<Edificio> getEdificioByCodigo(int codigo) {
		return edificioRepository.findById(codigo);
	}
	public Optional<Edificio> getEdificioByNombreAndDireccion(String nombre, String direccion) {
		return edificioRepository.findByNombreAndDireccion(nombre,direccion);
	}


	public void saveEdificio(Edificio edificio) {
	    edificioRepository.save(edificio);
	}

	public void deleteAllEdificios(Edificio edificio) {
	    edificioRepository.deleteAll();
	}

	public void deleteEdificio(Edificio edificio) {
	    edificioRepository.delete(edificio);
	}

	public void updateEdificioByID(int idEdificio, Edificio edificioNuevo) {
	    
	    Optional<Edificio> edificioOptional = edificioRepository.findById(idEdificio);

	    if (edificioOptional.isPresent()) {
	        Edificio edificio = edificioOptional.get();
	        edificio.update(edificioNuevo);
	        edificioRepository.save(edificio);
	    }
	}
	public List<Edificio> getEdificioByDuenio(String documento, int codigo)
	{
		return edificioRepository.findEdificiosByDuenioDocumentoAndCodigoEdificio(documento, codigo);
	}
	public List<Edificio> getEdificiByInquilino(String documento, int codigo)
	{
		return edificioRepository.findEdificiosByInquilinoDocumentoAndCodigoEdificio(documento, codigo);
	}

}
