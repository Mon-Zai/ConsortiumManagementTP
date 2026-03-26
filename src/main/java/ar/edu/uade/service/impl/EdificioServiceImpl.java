package ar.edu.uade.service.impl;

import ar.edu.uade.daos.*;
import ar.edu.uade.dtos.EdificioDTO;
import ar.edu.uade.exceptions.ReclamoException;
import ar.edu.uade.exceptions.UnidadException;
import ar.edu.uade.model.Edificio;
import ar.edu.uade.model.Persona;
import ar.edu.uade.model.Unidad;
import ar.edu.uade.service.EdificioService;
import ar.edu.uade.exceptions.EdificioException;
import ar.edu.uade.exceptions.PersonaException;
import ar.edu.uade.service.UnidadService;
import ar.edu.uade.views.UnidadView;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import ar.edu.uade.views.EdificioView;
import ar.edu.uade.views.PersonaView;

import java.util.*;

@Service
public class EdificioServiceImpl implements EdificioService {

    private final EdificioDAO edificioDAO;
    private final UnidadDAO unidadDAO;
    private final PersonaDAO personaDAO;
    private final UnidadService unidadService;

    public EdificioServiceImpl(EdificioDAO edificioDAO, UnidadDAO unidadDAO, DuenioDAO duenioDAO, HabitanteDAO habitanteDAO, InquilinoDAO inquilinoDAO, PersonaDAO personaDAO, UnidadService unidadService) {
        this.edificioDAO = edificioDAO;
        this.unidadDAO = unidadDAO;
        this.personaDAO = personaDAO;
        this.unidadService = unidadService;
    }

    @Override
    public List<EdificioView> getAllEdificios() {
        return edificioDAO.getAllEdificios().stream()
                                            .map(edificio -> edificio.toView())
                                            .toList();
    }
    @Override
    public EdificioView getEdificioByID(int id) throws EdificioException {
        Optional<Edificio> edficioOptional = edificioDAO.getEdificioByCodigo(id);
        if(edficioOptional.isEmpty()){
            throw new EdificioException("Edificio no encontrado");
        }
        EdificioView edificio = edficioOptional.get().toView();
        return edificio;
    }
    @Override
    @Transactional
    public List<EdificioView> getEdificiosByPersona(String documento) throws PersonaException {
        List<EdificioView> edificios = new ArrayList<EdificioView>();
        List<EdificioView> edificioByDuenio=getEdificiosByDuenio(documento);
        List<EdificioView> edificiosByInquilino=getEdificiosByInquilino(documento);
        List<EdificioView> edificiosByHabitante=getEdificiosByHabitante(documento);

        edificios.addAll(edificioByDuenio);
        edificios.addAll(edificiosByInquilino);
        edificios.addAll(edificiosByHabitante);
        return  edificios
                .stream()
                .distinct()
                .sorted(Comparator.comparing(EdificioView::getCodigo))
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<EdificioView> getEdificiosByDuenio(String documento) throws PersonaException {
        if(personaDAO.getPersonaByDocumento(documento).isEmpty()){
            throw new PersonaException("Persona no encontrada");
        }
        List<EdificioView> edificios = new ArrayList<EdificioView>();
        edificios = unidadDAO.getUnidadByDuenio(documento)
                .stream()
                .map(unidad -> unidad.getEdificio().toView())
                .distinct()
                .sorted(Comparator.comparing(EdificioView::getCodigo))
                .toList();

        return  edificios;
    }

    @Override
    @Transactional
    public List<EdificioView> getEdificiosByInquilino(String documento) throws PersonaException {
        if(personaDAO.getPersonaByDocumento(documento).isEmpty()){
            throw new PersonaException("Persona no encontrada");
        }
        List<EdificioView> edificios = new ArrayList<EdificioView>();
        edificios = unidadDAO.getUnidadByInquilino(documento)
                .stream()
                .map(unidad -> unidad.getEdificio().toView())
                .distinct()
                .sorted(Comparator.comparing(EdificioView::getCodigo))
                .toList();
        return  edificios;
    }
    @Override
    @Transactional
    public List<EdificioView> getEdificiosByHabitante(String documento) throws PersonaException {
        if(personaDAO.getPersonaByDocumento(documento).isEmpty()){
            throw new PersonaException("Persona no encontrada");
        }
        List<EdificioView> edificios = new ArrayList<EdificioView>();
        edificios = unidadDAO.getUnidadByHabitante(documento)
                .stream()
                .map(unidad -> unidad.getEdificio().toView())
                .distinct()
                .sorted(Comparator.comparing(EdificioView::getCodigo))
                .toList();
        return  edificios;
    }

    @Override
    @Transactional
    public List<PersonaView> getAllDueniosFromEdificio(int codigo) throws EdificioException {
        Optional<Edificio> edificioOptional = edificioDAO.getEdificioByCodigo(codigo);
        if(edificioOptional.isEmpty()){
            throw new EdificioException("Edificio no encontrado");
        }
        Edificio edificio = edificioOptional.get();
        List<PersonaView> personas = new ArrayList<>();
        Set<Persona> duenios = edificio.duenios();
        for(Persona persona: new HashSet<>(duenios)){
            personas.add(persona.toView());
        }
        return personas;
    }

    @Override
    @Transactional
    public List<PersonaView> getAllInquilinosFromEdificio(int codigo) throws EdificioException {
        Optional<Edificio> edificioOptional = edificioDAO.getEdificioByCodigo(codigo);
        if(edificioOptional.isEmpty()){
            throw new EdificioException("Edificio no encontrado");
        }
        Edificio edificio = edificioOptional.get();
        List<PersonaView> personas = new ArrayList<>();
        Set<Persona> inquilinos = edificio.inquilinos();
        for(Persona persona: new HashSet<>(inquilinos)){
            personas.add(persona.toView());
        }
        return personas;
    }

    @Override
    @Transactional
    public List<PersonaView> getAllHabitantesFromEdificio(int codigo) throws EdificioException {
        Optional<Edificio> edificioOptional = edificioDAO.getEdificioByCodigo(codigo);
        if(edificioOptional.isEmpty()){
            throw new EdificioException("Edificio no encontrado");
        }
        Edificio edificio = edificioOptional.get();
        List<PersonaView> personas = new ArrayList<>();
        Set<Persona> habitantes = edificio.habitantes();
        for(Persona persona: new HashSet<>(habitantes)){
            personas.add(persona.toView());
        }
        return personas;
    }

    @Override
    @Transactional
    public void createEdificio(EdificioDTO edificioDTO) throws EdificioException {
        if(edificioDAO.getEdificioByNombreAndDireccion(edificioDTO.getNombre(),edificioDTO.getDireccion()).isPresent()){
            throw new EdificioException("El edificio ya existe");
        }
        edificioDAO.saveEdificio(new Edificio(edificioDTO.getNombre(),edificioDTO.getDireccion()));
    }

    @Override
    @Transactional
    public void deleteEdificioByID(int id) throws EdificioException, ReclamoException, UnidadException {
        Optional<Edificio> edficioOptional = edificioDAO.getEdificioByCodigo(id);
        if(edficioOptional.isEmpty()){
            throw new EdificioException("Edificio no encontrado");
        }
        List<Unidad> unidades = edficioOptional.get().getUnidades();
        for(Unidad unidad:unidades)
        {
            unidadService.deleteUnidadByID(unidad.getId());
        }
        edificioDAO.deleteEdificio(edficioOptional.get());
    }

}
