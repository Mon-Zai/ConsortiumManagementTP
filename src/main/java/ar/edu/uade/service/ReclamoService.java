package ar.edu.uade.service;
import ar.edu.uade.dtos.ImagenDTO;
import ar.edu.uade.exceptions.*;
import ar.edu.uade.model.Estado;
import ar.edu.uade.views.ReclamoView;

import java.time.LocalDate;
import java.util.List;

public interface ReclamoService {
    List<ReclamoView> getAllReclamos();
    void deleteReclamoByID(int nroReclamo) throws ReclamoException;
    List<ReclamoView> reclamosPorEdificio(int codigo) throws EdificioException, ReclamoException;
    List<ReclamoView> reclamosPorUnidad(int codigo, String piso, String numero) throws UnidadException, EdificioException;
    ReclamoView reclamoPorNroReclamo(int nroReclamo) throws ReclamoException;
    List<ReclamoView> reclamosPorPersona(String documento) throws PersonaException;
    int agregarReclamo(int codigo, String piso, String numero, String documento, String ubicacion, String descripcion, String descripcionTipoReclamo) throws EdificioException, UnidadException, PersonaException, TipoReclamoException;
    void eliminarReclamo(int nroReclamo) throws ReclamoException, ImagenException;
    void modificarReclamo(int nroReclamo, int codigo, String piso, String numero, String documento, String ubicacion, String descripcion, String descripcionTipoReclamo) throws ReclamoException, EdificioException, PersonaException, UnidadException, TipoReclamoException;
    void agregarImagenAReclamo(int nroReclamo, ImagenDTO imagenDTO) throws ReclamoException, ImagenException;
    void cambiarEstado(int nroReclamo, String estado) throws ReclamoException;
    Estado consultarEstado(int nroReclamo) throws ReclamoException;
    List<ReclamoView> listarReclamosPorDuenio(String documento) throws PersonaException;
    List<ReclamoView> listarReclamosPorInquilino(String documento) throws PersonaException;
    List<ReclamoView> listarReclamosPorHabitante(String documento) throws PersonaException;
    List<ReclamoView> filtrarReclamosDeZonasComunesXEdificio(int codigo) throws EdificioException, ReclamoException;
    List<ReclamoView> reclamoEntreFechas(LocalDate desde, LocalDate hasta);
    List<ReclamoView> reclamosDesde( LocalDate desde);
    List<ReclamoView> reclamosHasta(LocalDate desde);
    List<ReclamoView> reclamosPorEstado(String estado)throws ReclamoException;
    List<ReclamoView> reclamosPorTipo( String descripcion)throws TipoReclamoException;
}
