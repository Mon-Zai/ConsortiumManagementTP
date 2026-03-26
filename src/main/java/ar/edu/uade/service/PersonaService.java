package ar.edu.uade.service;

import ar.edu.uade.dtos.PersonaDTO;
import ar.edu.uade.exceptions.PersonaException;
import ar.edu.uade.exceptions.ReclamoException;
import ar.edu.uade.views.PersonaView;

import java.util.List;

public interface PersonaService {
    List<PersonaView> getAllPersonas();
    PersonaView getPersonaByDocumento(String documento) throws PersonaException;
    void savePersona(PersonaDTO personaDTO) throws PersonaException;
    void deletePersonaByDocumento(String documento) throws PersonaException, ReclamoException;
}
