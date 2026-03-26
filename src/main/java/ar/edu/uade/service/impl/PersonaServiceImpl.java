package ar.edu.uade.service.impl;

import java.util.List;
import java.util.Optional;

import ar.edu.uade.daos.UnidadDAO;
import ar.edu.uade.daos.UsuarioDAO;
import ar.edu.uade.dtos.PersonaDTO;
import ar.edu.uade.exceptions.ReclamoException;
import ar.edu.uade.model.Unidad;
import ar.edu.uade.model.Usuario;
import ar.edu.uade.service.ReclamoService;
import ar.edu.uade.service.UsuarioService;
import ar.edu.uade.views.PersonaView;
import ar.edu.uade.views.ReclamoView;
import ar.edu.uade.views.UsuarioView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ar.edu.uade.daos.PersonaDAO;
import ar.edu.uade.model.Persona;
import ar.edu.uade.service.PersonaService;
import ar.edu.uade.exceptions.PersonaException;

@Service
public class PersonaServiceImpl implements PersonaService {
    private final PersonaDAO personaDAO;
    private final ReclamoService reclamoService;
    private final UsuarioService usuarioService;
    private final UnidadDAO unidadDAO;
    private final UsuarioDAO usuarioDAO;
    public PersonaServiceImpl(PersonaDAO personaDAO, ReclamoService reclamoService, UsuarioService usuarioService, UnidadDAO unidadDAO, UsuarioDAO usuarioDAO) {
        this.personaDAO = personaDAO;
        this.reclamoService = reclamoService;
        this.usuarioService = usuarioService;
        this.unidadDAO = unidadDAO;
        this.usuarioDAO = usuarioDAO;
    }

    @Override
    public List<PersonaView> getAllPersonas() {

        return personaDAO.getAllPersonas()
                .stream()
                .map(persona -> persona.toView())
                .toList();
    }

    @Override
    public PersonaView getPersonaByDocumento(String documento) throws PersonaException {
        Optional<Persona> personaOptional = personaDAO.getPersonaByDocumento(documento);
        if(personaOptional.isEmpty()){
            throw new PersonaException("Persona no encontrada");
        }
        return personaOptional.get().toView();
    }
    @Override
    public void savePersona(PersonaDTO personaDTO) throws PersonaException {
        Optional<Persona> personaOptional = personaDAO.getPersonaByDocumento(personaDTO.getDocumento());
        if(personaOptional.isPresent()) {
        	throw new PersonaException("La persona ya existe");
        }
        personaDAO.savePersona(new Persona(personaDTO.getDocumento(),personaDTO.getNombre()));
    }

    @Override
    public void deletePersonaByDocumento(String documento) throws PersonaException, ReclamoException {
        Optional<Persona> personaOptional = personaDAO.getPersonaByDocumento(documento);
    	if(personaOptional.isEmpty()) {
    		throw new PersonaException("Persona no encontrada");
    	}
        List<ReclamoView> reclamos = reclamoService.reclamosPorPersona(documento);
        for(ReclamoView reclamoView: reclamos)
        {
            reclamoService.deleteReclamoByID(reclamoView.getNroReclamo());
        }
        Optional<Usuario> usuarioOptional = usuarioDAO.getUsuarioByDocumento(documento);
        if(usuarioOptional.isPresent())
        {
            usuarioService.deleteUsuario(documento);
        }
        List<Unidad> unidadesDuenio = unidadDAO.getUnidadByDuenio(documento);
        List<Unidad> unidadesInquilino = unidadDAO.getUnidadByInquilino(documento);
        for(Unidad unidad: unidadesDuenio)
        {
            unidad.borrarDuenio(personaOptional.get());
        }
        for(Unidad unidad: unidadesInquilino)
        {
            unidad.borrarInquilino(personaOptional.get());
        }
        personaDAO.deletePersona(personaOptional.get());

    }
}
