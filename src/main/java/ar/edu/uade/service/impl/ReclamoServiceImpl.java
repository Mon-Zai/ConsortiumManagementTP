package ar.edu.uade.service.impl;

import ar.edu.uade.daos.*;
import ar.edu.uade.dtos.ImagenDTO;
import ar.edu.uade.exceptions.*;
import ar.edu.uade.model.*;
import ar.edu.uade.service.ImagenService;
import ar.edu.uade.service.ReclamoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ar.edu.uade.model.Estado;
import ar.edu.uade.views.ReclamoView;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ReclamoServiceImpl implements ReclamoService {
    private final ReclamoDAO reclamoDAO;
    private final EdificioDAO edificioDAO;
    private final UnidadDAO unidadDAO;
    private final PersonaDAO personaDAO;
    private final TipoReclamoDAO tipoReclamoDAO;

    private final ImagenService imagenService;

    @Autowired
    public ReclamoServiceImpl(ReclamoDAO reclamoDAO, EdificioDAO edificioDAO, UnidadDAO unidadDAO, PersonaDAO personaDAO, TipoReclamoDAO tipoReclamoDAO, ImagenService imagenService) {
        this.reclamoDAO = reclamoDAO;
        this.edificioDAO = edificioDAO;
        this.unidadDAO = unidadDAO;
        this.personaDAO = personaDAO;
        this.tipoReclamoDAO = tipoReclamoDAO;
        this.imagenService = imagenService;
    }

    @Override
    public List<ReclamoView> getAllReclamos() {
        List<Reclamo> reclamos = reclamoDAO.getAllReclamos();
        return reclamos.stream()
                .map(Reclamo::toView)
                .collect(Collectors.toList()); // Recoge los resultados en una lista
    }

    @Override
    public void deleteReclamoByID(int nroReclamo) throws ReclamoException {
        Reclamo reclamo = reclamoDAO.getReclamoByID(nroReclamo)
                .orElseThrow(() -> new ReclamoException("Reclamo no encontrado"));
        reclamoDAO.deleteReclamo(reclamo);
    }

    @Override
    public List<ReclamoView> reclamosPorEdificio(int codigo) throws EdificioException, ReclamoException {
        Edificio edificio = edificioDAO.getEdificioByCodigo(codigo)
                .orElseThrow(() -> new EdificioException("Edificio no encontrado"));

        List<Reclamo> reclamos = reclamoDAO.findByEdificio(edificio);

        if (reclamos.isEmpty()) {
            throw new ReclamoException("Reclamo no encontrado");
        }

        return reclamos.stream()
                .map(Reclamo::toView)
                .collect(Collectors.toList());
    }

    @Override
    public List<ReclamoView> reclamosPorUnidad(int codigo, String piso, String numero) throws UnidadException, EdificioException {
        Edificio edificio = edificioDAO.getEdificioByCodigo(codigo)
                .orElseThrow(() -> new EdificioException("Edificio no encontrado"));

        Unidad unidad = unidadDAO.getUnidadPorAtributos(piso, numero, edificio)
                .orElseThrow(() -> new UnidadException("Unidad no encontrada"));

        List<Reclamo> reclamosPorUnidad = reclamoDAO.findByUnidad(unidad);

        return reclamosPorUnidad.stream()
                .map(Reclamo::toView) // Convierte cada Reclamo a ReclamoView
                .collect(Collectors.toList()); // Recoge los resultados en una lista
    }

    @Override
    public ReclamoView reclamoPorNroReclamo(int nroReclamo) throws ReclamoException {
        Reclamo reclamo = reclamoDAO.getReclamoByID(nroReclamo)
                .orElseThrow(() -> new ReclamoException("Reclamo no encontrado"));
        return reclamo.toView();
    }

    @Override
    public List<ReclamoView> reclamosPorPersona(String documento) throws PersonaException {
        Persona persona = personaDAO.getPersonaByDocumento(documento)
                .orElseThrow(() -> new PersonaException("Persona no encontrada"));

        List<Reclamo> reclamosPorPersona = reclamoDAO.findByPersona(persona);
        return reclamosPorPersona.stream()
                .map(Reclamo::toView)
                .collect(Collectors.toList());
    }

    @Override
    public int agregarReclamo(int codigo, String piso, String numero, String documento, String ubicacion, String descripcion, String descripcionTipoReclamo) throws EdificioException, UnidadException, PersonaException, TipoReclamoException {
        if(codigo==0)
        {
            throw new EdificioException("Edificio no encontrado");
        }
        Edificio edificio = edificioDAO.getEdificioByCodigo(codigo)
                .orElseThrow(() -> new EdificioException("Edificio no encontrado"));
        TipoReclamo tipoReclamo = tipoReclamoDAO.getTipoReclamoByDescripcion(descripcionTipoReclamo)
                .orElseThrow(() -> new TipoReclamoException("Tipo reclamo no encontrado"));
        Persona persona= personaDAO.getPersonaByDocumento(documento)
                .orElseThrow (()-> new PersonaException("Persona no encontrada"));

        Unidad unidad=null;
        String location ="";
        if(!piso.isEmpty() && !numero.isEmpty())
        {
            Optional<Unidad> unidadOptional = unidadDAO.getUnidadPorAtributos(piso, numero, edificio);

            if(!unidadOptional.isEmpty())
            {
                if(!estaHabilitado(unidadOptional.get(),documento))
                {
                    throw  new PersonaException("La persona no esta autorizada para realizar un reclamo en la unidad");
                }
                location="UNIDAD: ";
                unidad = unidadOptional.get();
            }
            else
            {
                throw new UnidadException("Unidad no encontrada");
            }
        }
        else {
            List<Edificio> esDuenioDe = edificioDAO.getEdificioByDuenio(documento, codigo);
            List<Edificio> esInquilinoDe = edificioDAO.getEdificiByInquilino(documento, codigo);
            if(esDuenioDe.isEmpty() && esInquilinoDe.isEmpty())
            {
                throw  new PersonaException("La persona no esta autorizada para realizar un reclamo en la unidad");
            }
            unidad = unidadDAO.getUnidadByID(0)
                    .orElseThrow(()-> new UnidadException("Unidad no encontrada"));
            location="ZONA COMUN: ";

        }

        Reclamo reclamo = new Reclamo(persona, edificio, location+ubicacion, descripcion, unidad, tipoReclamo);
        reclamoDAO.saveReclamo(reclamo);
        return  reclamo.getNroReclamo();
    }
    private Boolean estaHabilitado(Unidad unidad, String documento) throws EdificioException {
        boolean estaHabilitado = false;
        List<Persona> inquilinos = unidad.getInquilinos();
        List<Persona> duenios = unidad.getDuenios();

        if(inquilinos.size()>0)
        {
            for(Persona inquilino: inquilinos)
            {
                if(inquilino.getDocumento().equals(documento))
                {
                    estaHabilitado=true;
                    break;
                }
            }
        }
        else
        {
            for(Persona duenio: duenios)
            {
                if(duenio.getDocumento().equals(documento))
                {
                    estaHabilitado=true;
                    break;
                }
            }
        }
        return estaHabilitado;
    }

    @Override
    public void eliminarReclamo(int nroReclamo) throws ReclamoException, ImagenException {
        Reclamo reclamo = reclamoDAO.getReclamoByID(nroReclamo)
                .orElseThrow(() -> new ReclamoException("Reclamo no encontrado"));
        List<Imagen> imagenes=reclamo.getImagenes();
        for(Imagen imagen: imagenes)
        {
            imagenService.deleteImagenByID(imagen.getNumero());
        }
        reclamoDAO.deleteReclamo(reclamo);
    }

    @Override
    public void modificarReclamo(int nroReclamo, int codigo, String piso, String numero, String documento, String ubicacion, String descripcion, String descripcionTipoReclamo)
            throws ReclamoException, EdificioException, PersonaException, UnidadException, TipoReclamoException {


        Reclamo reclamo = reclamoDAO.getReclamoByID(nroReclamo)
                .orElseThrow(() -> new ReclamoException("Reclamo no encontrado"));

        Edificio edificio = edificioDAO.getEdificioByCodigo(codigo)
                .orElseThrow(() -> new EdificioException("Edificio no encontrado"));

        Unidad unidad = unidadDAO.getUnidadPorAtributos(piso, numero, edificio)
                .orElseThrow(() -> new UnidadException("Unidad no encontrada"));

        Persona usuario = personaDAO.getPersonaByDocumento(documento)
                .orElseThrow(() -> new PersonaException("Persona no encontrada"));

        TipoReclamo tipoReclamoExistente = tipoReclamoDAO.getTipoReclamoByDescripcion(descripcionTipoReclamo)
                .orElseThrow(() -> new TipoReclamoException("Tipo reclamo no encontrado"));

        if (!tipoReclamoExistente.getDescripcion().equals(descripcionTipoReclamo)) {
            TipoReclamo nuevoTipoReclamo = new TipoReclamo(descripcionTipoReclamo);
            tipoReclamoDAO.saveTipoReclamo(nuevoTipoReclamo);
            reclamo.setTipoReclamo(nuevoTipoReclamo);
        } else {
            reclamo.setTipoReclamo(tipoReclamoExistente);
        }

        Reclamo reclamoModificado = new Reclamo(usuario, edificio, ubicacion, descripcion, unidad, reclamo.getTipoReclamo());
        reclamoModificado.setImagenes(reclamo.getImagenes());
        reclamoDAO.updateReclamoByID(nroReclamo, reclamoModificado);

        if (!tipoReclamoExistente.equals(reclamo.getTipoReclamo())) {
            tipoReclamoDAO.deleteTipoReclamo(tipoReclamoExistente);
        }
    }

    @Override
    public void agregarImagenAReclamo(int nroReclamo, ImagenDTO imagenDTO) throws ReclamoException, ImagenException {
        Reclamo reclamo = reclamoDAO.getReclamoByID(nroReclamo)
                .orElseThrow(() -> new ReclamoException("Reclamo no encontrado"));
        Imagen imagen = new Imagen(imagenDTO.getDireccion(),imagenDTO.getTipo(),reclamo);
        reclamo.agregarImagen(imagenService.addImagen(reclamo,imagen));
    }

    @Override
    public void cambiarEstado(int nroReclamo, String estado) throws ReclamoException {
        Reclamo reclamo = reclamoDAO.getReclamoByID(nroReclamo)
                .orElseThrow(() -> new ReclamoException("Reclamo no encontrado"));
        if(!validateEstado(estado))
        {
            throw new ReclamoException("Estado invalido");
        }
        reclamo.cambiarEstado(Estado.valueOf(estado.toUpperCase()));
        reclamoDAO.saveReclamo(reclamo);
    }
    private boolean validateEstado(String estado){
        boolean isValid=false;
        for(Estado e: Estado.values())
        {
            if(e.name().equalsIgnoreCase(estado))
            {
                isValid=true;
                break;
            }
        }
        return  isValid;
    }

    @Override
    public Estado consultarEstado(int nroReclamo) throws ReclamoException {
        Reclamo reclamo = reclamoDAO.getReclamoByID(nroReclamo)
                .orElseThrow(() -> new ReclamoException("Reclamo no encontrado"));
        return reclamo.getEstado();
    }

    @Override
    public List<ReclamoView> listarReclamosPorDuenio(String documento) throws PersonaException {
        Persona persona = personaDAO.getPersonaByDocumento(documento)
                .orElseThrow(() -> new PersonaException("Persona no encontrada"));

        List<Unidad> unidadesPersonaEsDueño = persona.getUnidadesDuenios();
        List<Reclamo> reclamosXPersona = reclamoDAO.findByPersona(persona);
        Set<Unidad> unidadesSet = new HashSet<>(unidadesPersonaEsDueño);

        return reclamosXPersona.stream()
                .filter(reclamo -> unidadesSet.contains(reclamo.getUnidad()))
                .map(Reclamo::toView)
                .collect(Collectors.toList());
    }

    @Override
    public List<ReclamoView> listarReclamosPorInquilino(String documento) throws PersonaException {
        Persona persona = personaDAO.getPersonaByDocumento(documento)
                .orElseThrow(() -> new PersonaException("Persona no encontrada"));

        List<Unidad> unidadesPersonaEsInquilino = persona.getUnidadesInquilinos();
        List<Reclamo> reclamosXPersona = reclamoDAO.findByPersona(persona);
        Set<Unidad> unidadesSet = new HashSet<>(unidadesPersonaEsInquilino);

        return reclamosXPersona.stream()
                .filter(reclamo -> unidadesSet.contains(reclamo.getUnidad()))
                .map(Reclamo::toView)
                .collect(Collectors.toList());
    }

    @Override
    public List<ReclamoView> listarReclamosPorHabitante(String documento) throws PersonaException {
        Persona persona = personaDAO.getPersonaByDocumento(documento)
                .orElseThrow(() -> new PersonaException("Persona no encontrada"));

        List<Unidad> unidadesPersonaEsHabitante = persona.getUnidadesHabitantes();
        List<Reclamo> reclamosXPersona = reclamoDAO.findByPersona(persona);
        Set<Unidad> unidadesSet = new HashSet<>(unidadesPersonaEsHabitante);

        return reclamosXPersona.stream()
                .filter(reclamo -> unidadesSet.contains(reclamo.getUnidad()))
                .map(Reclamo::toView)
                .collect(Collectors.toList());
    }

    @Override
    public List<ReclamoView> filtrarReclamosDeZonasComunesXEdificio(int codigo) throws EdificioException, ReclamoException {
        return reclamosPorEdificio(codigo).stream()
                .filter(reclamo -> reclamo.getUbicacion().contains("ZONA COMUN"))
                .collect(Collectors.toList());
    }

    @Override
    public List<ReclamoView> reclamoEntreFechas(LocalDate desde, LocalDate hasta) {

        return reclamoDAO.findByBetweenDates(desde,hasta)
                .stream()
                .map(Reclamo::toView)
                .toList();
    }

    @Override
    public List<ReclamoView> reclamosDesde(LocalDate desde) {

        return reclamoDAO.findByFechaDesde(desde)
                .stream()
                .map(Reclamo::toView)
                .toList();
    }

    @Override
    public List<ReclamoView> reclamosHasta(LocalDate desde)  {

        return reclamoDAO.findByFechaHasta(desde)
                .stream()
                .map(Reclamo::toView)
                .toList();
    }

    @Override
    public List<ReclamoView> reclamosPorEstado(String estado) throws ReclamoException {

        if(!validateEstado(estado))
        {
            throw new ReclamoException("Estado invalido");
        }

        return reclamoDAO.findByEstado(Estado.valueOf(estado.toUpperCase()))
                .stream()
                .map(Reclamo::toView)
                .toList();
    }
    @Override
    public List<ReclamoView> reclamosPorTipo(String descripcion) throws TipoReclamoException {
        TipoReclamo tipoReclamo = tipoReclamoDAO.getTipoReclamoByDescripcion(descripcion)
                .orElseThrow(() -> new TipoReclamoException("Tipo de Reclamo no encontrado"));
        List<Reclamo> reclamos = reclamoDAO.findByTipoReclamo(tipoReclamo);
        return reclamos
                .stream()
                .map(Reclamo::toView)
                .toList();
    }

}
