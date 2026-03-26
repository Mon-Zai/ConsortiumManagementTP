package ar.edu.uade.daos;

import java.util.List;
import java.util.Optional;

import ar.edu.uade.repository.PersonaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import ar.edu.uade.model.Persona;
@Component
public class PersonaDAO {
	@Autowired
	PersonaRepository personaRepository;

	public List<Persona> getAllPersonas(){
		return personaRepository.findAll();
	}
	
	public Optional<Persona> getPersonaByDocumento(String documento) {
		return personaRepository.findById(documento);
	}
	
	public void savePersona(Persona persona) {
	    personaRepository.save(persona);
	}

	public void deleteAllPersonas(Persona persona) {
	    personaRepository.deleteAll();
	}

	public void deletePersona(Persona persona) {
	    personaRepository.delete(persona);
	}

	public void updatePersonaByID(String documento, Persona personaNueva) {
	    
	    Optional<Persona> personaOptional = personaRepository.findById(documento);

	    if (personaOptional.isPresent()) {
	        Persona persona = personaOptional.get();
	        persona.update(personaNueva);
	        personaRepository.save(persona);
	    }
	}

}
