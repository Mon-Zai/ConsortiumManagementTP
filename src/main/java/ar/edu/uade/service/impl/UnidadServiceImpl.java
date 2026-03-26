package ar.edu.uade.service.impl;

import ar.edu.uade.daos.EdificioDAO;
import ar.edu.uade.daos.PersonaDAO;
import ar.edu.uade.daos.UnidadDAO;
import ar.edu.uade.dtos.UnidadDTO;
import ar.edu.uade.exceptions.ReclamoException;
import ar.edu.uade.model.Edificio;
import ar.edu.uade.model.Persona;
import ar.edu.uade.model.Unidad;
import ar.edu.uade.service.ReclamoService;
import ar.edu.uade.service.UnidadService;
import ar.edu.uade.exceptions.EdificioException;
import ar.edu.uade.exceptions.PersonaException;
import ar.edu.uade.exceptions.UnidadException;
import ar.edu.uade.views.ReclamoView;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import ar.edu.uade.views.PersonaView;
import ar.edu.uade.views.UnidadView;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UnidadServiceImpl implements UnidadService {

    private final UnidadDAO unidadDAO;
    private final EdificioDAO edificioDAO;
    private  final PersonaDAO personaDAO;
    private final ReclamoService reclamoService;

    public UnidadServiceImpl(UnidadDAO unidadDAO, EdificioDAO edificioDAO, PersonaDAO personaDAO, ReclamoService reclamoService) {
        this.unidadDAO = unidadDAO;
        this.edificioDAO = edificioDAO;
        this.personaDAO = personaDAO;
        this.reclamoService = reclamoService;
    }
    @Override
    public List<UnidadView> getAllUnidades() {
        return unidadDAO.getAllUnidades()
                .stream()
                .map(unidad -> unidad.toView())
                .toList();
    }
    @Override
    public UnidadView getUnidadByID(int id) throws UnidadException {
        Optional<Unidad> unidadOptional = unidadDAO.getUnidadByID(id);
        if(unidadOptional.isEmpty()){
            throw new UnidadException("Unidad no encontrada");
        }
        UnidadView unidad = unidadOptional.get().toView();
        return unidad;
    }
    @Override
    public List<UnidadView> getUnidadesByEdificio(int codigo) throws EdificioException {
        Optional<Edificio> edificioOptional = edificioDAO.getEdificioByCodigo(codigo);
        if(edificioOptional.isEmpty())
        {
            throw new EdificioException("Edificio no encontrado");
        }
        List<UnidadView> unidades = edificioOptional.get().getUnidades()
                .stream()
                .map(unidad -> unidad.toView())
                .toList();

        return unidades;
    }
    @Override
    public List<PersonaView> getDueniosByUnidad(int codigo, String piso, String numero) throws UnidadException, EdificioException {
        Optional<Edificio> edificioOptional = edificioDAO.getEdificioByCodigo(codigo);
        if(edificioOptional.isEmpty())
        {
            throw new EdificioException("Edificio no encontrado");
        }
        Optional<Unidad> unidadOptional = unidadDAO.getUnidadPorAtributos(piso,numero,edificioOptional.get());
        if(unidadOptional.isEmpty())
        {
            throw new UnidadException("Unidad no encontrada");

        }
        Unidad unidad = unidadOptional.get();
        return unidad.getDuenios()
                .stream()
                .map(Persona::toView)
                .toList();
    }
    @Override
    public List<PersonaView> getInquilinosByUnidad(int codigo, String piso, String numero) throws UnidadException, EdificioException {
        Optional<Edificio> edificioOptional = edificioDAO.getEdificioByCodigo(codigo);
        if(edificioOptional.isEmpty())
        {
            throw new EdificioException("Edificio no encontrado");
        }
        Optional<Unidad> unidadOptional = unidadDAO.getUnidadPorAtributos(piso,numero,edificioOptional.get());
        if(unidadOptional.isEmpty())
        {
            throw new UnidadException("Unidad no encontrada");

        }
        Unidad unidad = unidadOptional.get();
        return unidad.getInquilinos()
                    .stream()
                .map(persona -> persona.toView())
                .toList();
    }

    @Override
    public List<UnidadView> getByEdificiosAndDocumento(int codigo, String documento) throws EdificioException, PersonaException {
        Optional<Edificio> edificioOptional = edificioDAO.getEdificioByCodigo(codigo);
        if(edificioOptional.isEmpty())
        {
            throw new EdificioException("Edificio no encontrado");
        }
        Optional<Persona> personaOptional = personaDAO.getPersonaByDocumento(documento);
        if(personaOptional.isEmpty())
        {
            throw new PersonaException("Persona no encontrada");
        }
        Set<UnidadView> unidades = edificioOptional.get()
                .getUnidades()
                .stream()
                .filter(unidad -> unidad.getDuenios()
                        .stream()
                        .anyMatch(persona -> persona.getDocumento().equals(documento)))
                .map(Unidad::toView)
                .collect(Collectors.toSet());
        unidades.addAll(edificioOptional.get()
                .getUnidades()
                .stream()
                .filter(unidad -> unidad.getInquilinos()
                        .stream()
                        .anyMatch(persona -> persona.getDocumento().equals(documento)))
                .map(Unidad::toView)
                .collect(Collectors.toSet()));
        return List.copyOf(unidades);
    }

    @Override
    @Transactional
    public void createUnidad(UnidadDTO unidadDTO) throws UnidadException, EdificioException{
        Optional<Edificio> edificioOptional = edificioDAO.getEdificioByCodigo(unidadDTO.getCodigoEdificio());
        if(edificioOptional.isEmpty()){
            throw new EdificioException("Edificio no encontrado");
        }
        Optional<Unidad> unidadOptional = unidadDAO.getUnidadPorAtributos(unidadDTO.getPiso(),unidadDTO.getNumero(),edificioOptional.get());
        if(unidadOptional.isPresent()){
            throw new UnidadException("La unidad ya existe");
        }
        Unidad unidad = new Unidad(unidadDTO.getPiso(),unidadDTO.getNumero(),edificioOptional.get());
        unidadDAO.saveUnidad(unidad);
    }

    @Override
    @Transactional
    public void deleteUnidadByID(int id) throws UnidadException, EdificioException, ReclamoException {
        Optional<Unidad> unidadOptional = unidadDAO.getUnidadByID(id);
        if(unidadOptional.isEmpty()){
            throw new UnidadException("Unidad no encontrada");
        }
        Unidad unidad = unidadOptional.get();
        unidad.setDuenios(new ArrayList<Persona>());
        unidad.setInquilinos(new ArrayList<Persona>());

        List<ReclamoView> reclamos =reclamoService.reclamosPorUnidad(unidad.getEdificio().getCodigo(),unidad.getPiso(),unidad.getNumero());
        for(ReclamoView reclamoView: reclamos)
        {
            reclamoService.deleteReclamoByID(reclamoView.getNroReclamo());
        }
        unidadDAO.deleteUnidad(unidadOptional.get());
    }

    @Override
    @Transactional
    public void transferirUnidad(int codigo, String piso, String numero, String documento) throws EdificioException, UnidadException, PersonaException {
        Optional<Edificio> edificioOptional = edificioDAO.getEdificioByCodigo(codigo);
        if(edificioOptional.isEmpty())
        {
            throw new EdificioException("Edificio no encontrado");
        }
        Optional<Unidad> unidadOptional = unidadDAO.getUnidadPorAtributos(piso, numero,edificioOptional.get());
        if(unidadOptional.isEmpty()){
            throw new UnidadException("La unidad ya existe");
        }
        Optional<Persona> personaOptional = personaDAO.getPersonaByDocumento(documento);
        if(personaOptional.isEmpty()){
            throw new PersonaException("Persona no encontrada");
        }
        unidadOptional.get().transferir(personaOptional.get());
        unidadDAO.saveUnidad(unidadOptional.get());
    }

    @Override
    @Transactional
    public void agregarDuenioToUnidad(int codigo, String piso, String numero, String documento) throws UnidadException, PersonaException, EdificioException {
        Optional<Edificio> edificioOptional = edificioDAO.getEdificioByCodigo(codigo);
        if(edificioOptional.isEmpty())
        {
            throw new EdificioException("Edificio no encontrado");
        }
        Optional<Unidad> unidadOptional = unidadDAO.getUnidadPorAtributos(piso, numero,edificioOptional.get());
        if(unidadOptional.isEmpty()){
            throw new UnidadException("Unidad no encontrada");
        }
        Optional<Persona> personaOptional = personaDAO.getPersonaByDocumento(documento);
        if(personaOptional.isEmpty()){
            throw new PersonaException("Persona no encontrada");
        }
        unidadOptional.get().agregarDuenio(personaOptional.get());
        unidadDAO.saveUnidad(unidadOptional.get());
    }

    @Override
    @Transactional
    public void alquilarUnidad(int codigo, String piso, String numero, String documento) throws UnidadException, EdificioException, PersonaException {
        Optional<Edificio> edificioOptional = edificioDAO.getEdificioByCodigo(codigo);
        if(edificioOptional.isEmpty())
        {
            throw new EdificioException("Edificio no encontrado");
        }
        Optional<Unidad> unidadOptional = unidadDAO.getUnidadPorAtributos(piso, numero,edificioOptional.get());
        if(unidadOptional.isEmpty()){
            throw new UnidadException("Unidad no encontrada");
        }
        Optional<Persona> personaOptional = personaDAO.getPersonaByDocumento(documento);
        if(personaOptional.isEmpty()){
            throw new PersonaException("Persona no encontrada");
        }
        unidadOptional.get().alquilar(personaOptional.get());
        unidadDAO.saveUnidad(unidadOptional.get());
    }

    @Override
    @Transactional
    public void agregarInquilinoUnidad(int codigo, String piso, String numero, String documento) throws UnidadException, EdificioException, PersonaException {
        Optional<Edificio> edificioOptional = edificioDAO.getEdificioByCodigo(codigo);
        if(edificioOptional.isEmpty())
        {
            throw new EdificioException("Edificio no encontrado");
        }
        Optional<Unidad> unidadOptional = unidadDAO.getUnidadPorAtributos(piso, numero,edificioOptional.get());
        if(unidadOptional.isEmpty()){
            throw new UnidadException("Unidad no encontrada");
        }
        Optional<Persona> personaOptional = personaDAO.getPersonaByDocumento(documento);
        if(personaOptional.isEmpty()){
            throw new PersonaException("Persona no encontrada");
        }
        unidadOptional.get().agregarInquilino(personaOptional.get());
        unidadDAO.saveUnidad(unidadOptional.get());
    }

    @Override
    @Transactional
    public void liberarUnidad(int codigo, String piso, String numero) throws UnidadException, EdificioException {
        Optional<Edificio> edificioOptional = edificioDAO.getEdificioByCodigo(codigo);
        if(edificioOptional.isEmpty())
        {
            throw new EdificioException("Edificio no encontrado");
        }
        Optional<Unidad> unidadOptional = unidadDAO.getUnidadPorAtributos(piso, numero,edificioOptional.get());
        if(unidadOptional.isEmpty()){
            throw new UnidadException("Unidad no encontrada");
        }
        unidadOptional.get().liberar();
        unidadDAO.saveUnidad(unidadOptional.get());
    }

    @Override
    @Transactional
    public void habitarUnidad(int codigo, String piso, String numero) throws UnidadException, EdificioException {
        Optional<Edificio> edificioOptional = edificioDAO.getEdificioByCodigo(codigo);
        if(edificioOptional.isEmpty())
        {
            throw new EdificioException("Edificio no encontrado");
        }
        Optional<Unidad> unidadOptional = unidadDAO.getUnidadPorAtributos(piso, numero,edificioOptional.get());
        if(unidadOptional.isEmpty()){
            throw new UnidadException("Unidad no encontrada");
        }
        unidadOptional.get().habitar();
        unidadDAO.saveUnidad(unidadOptional.get());
    }
}
