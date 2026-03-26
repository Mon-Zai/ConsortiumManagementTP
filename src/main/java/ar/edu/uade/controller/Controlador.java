package ar.edu.uade.controller;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import ar.edu.uade.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import ar.edu.uade.daos.EdificioDAO;
import ar.edu.uade.daos.PersonaDAO;
import ar.edu.uade.daos.ReclamoDAO;
import ar.edu.uade.daos.TipoReclamoDAO;
import ar.edu.uade.daos.UnidadDAO;
import ar.edu.uade.exceptions.EdificioException;
import ar.edu.uade.exceptions.PersonaException;
import ar.edu.uade.exceptions.ReclamoException;
import ar.edu.uade.exceptions.UnidadException;
import ar.edu.uade.views.EdificioView;
import ar.edu.uade.model.Estado;
import ar.edu.uade.views.PersonaView;
import ar.edu.uade.views.ReclamoView;
import ar.edu.uade.views.UnidadView;
@Controller
public class Controlador {
	private Controlador() { }

	@Autowired
	PersonaDAO personaDAO;
	@Autowired
	EdificioDAO edificioDAO;
	@Autowired
	ReclamoDAO reclamoDAO;
	@Autowired
	TipoReclamoDAO tipoReclamoDAO;
	@Autowired 
	UnidadDAO unidadDAO;

	private Edificio buscarEdificio(int codigo) throws EdificioException {
		return edificioDAO.getEdificioByCodigo(codigo).get();
	}

	private Unidad buscarUnidad(int codigo, String piso, String numero) throws UnidadException, EdificioException{
		Edificio e = buscarEdificio(codigo);
		return unidadDAO.getUnidadPorAtributos(piso, numero, e).get();
	}	
	
	private Persona buscarPersona(String documento) throws PersonaException {
		return personaDAO.getPersonaByDocumento(documento).get();
	}
	
	private Reclamo buscarReclamo(int numero) throws ReclamoException {
		return reclamoDAO.getReclamoByID(numero).get();
	}
	
	public List<EdificioView> getEdificios(){
		List<Edificio> edificios = edificioDAO.getAllEdificios();
		List<EdificioView> views = new ArrayList<EdificioView>();
		for (Edificio e : edificios) {
			views.add(e.toView());
		}
		return views;
	}

	public List<UnidadView> getUnidadesPorEdificio(int codigo) throws EdificioException{
		List<UnidadView> resultado = new ArrayList<UnidadView>();
		Edificio edificio = buscarEdificio(codigo);
		List<Unidad> unidades = edificio.getUnidades();
		for(Unidad unidad : unidades)
			resultado.add(unidad.toView());
		return resultado;
	}
	
	public List<PersonaView> habilitadosPorEdificio(int codigo) throws EdificioException{
		List<PersonaView> resultado = new ArrayList<PersonaView>();
		Edificio edificio = buscarEdificio(codigo);
		Set<Persona> habilitados = edificio.habilitados();
		for(Persona persona : habilitados)
			resultado.add(persona.toView());
		return resultado;
	}

	public List<PersonaView> dueniosPorEdificio(int codigo) throws EdificioException{
		List<PersonaView> resultado = new ArrayList<PersonaView>();
		Edificio edificio = buscarEdificio(codigo);
		Set<Persona> duenios = edificio.duenios();
		for(Persona persona : duenios)
			resultado.add(persona.toView());
		return resultado;
	}

	public List<PersonaView> habitantesPorEdificio(int codigo) throws EdificioException{
		List<PersonaView> resultado = new ArrayList<PersonaView>();
		Edificio edificio = buscarEdificio(codigo);
		Set<Persona> habitantes = edificio.habitantes();
		for(Persona persona : habitantes)
			resultado.add(persona.toView());
		return resultado;
	}

	public List<PersonaView> dueniosPorUnidad(int codigo, String piso, String numero) throws UnidadException,EdificioException{
		List<PersonaView> resultado = new ArrayList<PersonaView>();
		Unidad unidad = buscarUnidad(codigo, piso, numero);
		List<Persona> duenios = unidad.getDuenios();
		for(Persona persona : duenios)
			resultado.add(persona.toView());
		return resultado;
	}

	public List<PersonaView> inquilinosPorUnidad(int codigo, String piso, String numero) throws EdificioException,UnidadException{
		List<PersonaView> resultado = new ArrayList<PersonaView>();
		Unidad unidad = buscarUnidad(codigo, piso, numero);
		List<Persona> inquilinos = unidad.getInquilinos();
		for(Persona persona : inquilinos)
			resultado.add(persona.toView());
		return resultado;
	}
	
	public void transferirUnidad(int codigo, String piso, String numero, String documento) throws EdificioException,UnidadException, PersonaException {
		Unidad unidad = buscarUnidad(codigo, piso, numero);
		Persona persona = buscarPersona(documento);
		unidad.transferir(persona);
	}

	public void agregarDuenioUnidad(int codigo, String piso, String numero, String documento) throws EdificioException,UnidadException, PersonaException {
		Unidad unidad = buscarUnidad(codigo, piso, numero);
		Persona persona = buscarPersona(documento);
		unidad.agregarDuenio(persona);
	}

	public void alquilarUnidad(int codigo, String piso, String numero, String documento) throws UnidadException,EdificioException, PersonaException{
		Unidad unidad = buscarUnidad(codigo, piso, numero);
		Persona persona = buscarPersona(documento);
		unidad.alquilar(persona);
	}

	public void agregarInquilinoUnidad(int codigo, String piso, String numero, String documento) throws UnidadException, EdificioException, PersonaException{
		Unidad unidad = buscarUnidad(codigo, piso, numero);
		Persona persona = buscarPersona(documento);
		unidad.agregarInquilino(persona);
	}

	public void liberarUnidad(int codigo, String piso, String numero) throws UnidadException, EdificioException {
		Unidad unidad = buscarUnidad(codigo, piso, numero);
		unidad.liberar();
	}
	
	public void habitarUnidad(int codigo, String piso, String numero) throws UnidadException, EdificioException {
		Unidad unidad = buscarUnidad(codigo, piso, numero);
		unidad.habitar();;
	}
	
	public void agregarPersona(String documento, String nombre) {
		Persona persona = new Persona(documento, nombre);
		persona.save();
	}
	
	public void eliminarPersona(String documento) throws PersonaException {
		Persona persona = buscarPersona(documento);
		persona.delete();
	}
	
	public List<ReclamoView> reclamosPorEdificio(int codigo){
		List<ReclamoView> resultado = new ArrayList<ReclamoView>();
		return resultado;
	}

	public List<ReclamoView> reclamosPorUnidad(int codigo, String piso, String numero) throws UnidadException, EdificioException {
		Unidad unidad = buscarUnidad(codigo, piso, numero);
		List <Reclamo> reclamosPorUnidad = reclamoDAO.findByUnidad(unidad);
		
		//Listas de ReclamoView
		List<ReclamoView> reclamosPorUnidadView = new ArrayList<>();

		        // Recorrer cada reclamo en la lista de reclamosPorUnidad
		        for (Reclamo reclamo : reclamosPorUnidad) {
		            // Aplicar el método toView() y agregar el resultado a la nueva lista
		            ReclamoView reclamoView = reclamo.toView();
		            reclamosPorUnidadView.add(reclamoView);
		        }
		return reclamosPorUnidadView;
	}
	
	public ReclamoView reclamoPorNroReclamo(int nroReclamo) throws ReclamoException {
		Reclamo reclamo = buscarReclamo(nroReclamo);
		return reclamo.toView(); 
	}
	
	public List<ReclamoView> reclamosPorPersona(String documento) throws PersonaException {
		if (documento == null || documento.isEmpty()) {
	        throw new IllegalArgumentException("El documento no puede ser nulo o vacío.");
	    }
	    
	    Persona persona = buscarPersona(documento);
	    
	    if (persona == null) {
	        throw new PersonaException("Persona no encontrada.");
	    }
	    
	    List<Reclamo> reclamosPorPersona = reclamoDAO.findByPersona(persona);
	    
	    // Usar Streams para convertir a ReclamoView
	    return reclamosPorPersona.stream()
	        .map(Reclamo::toView)
	        .collect(Collectors.toList());
	}
 
	public int agregarReclamo(int codigo, String piso, String numero, String documento, String ubicacion, String descripcion, String descripcionTipoReclamo) throws EdificioException, UnidadException, PersonaException {
		Edificio edificio = buscarEdificio(codigo);
		Unidad unidad = buscarUnidad(codigo, piso, numero);
		Persona persona = buscarPersona(documento);
		TipoReclamo tipoReclamo = new TipoReclamo(descripcionTipoReclamo);
		tipoReclamoDAO.saveTipoReclamo(tipoReclamo);
		Reclamo reclamo = new Reclamo(persona, edificio, ubicacion, descripcion, unidad, tipoReclamo);
		reclamoDAO.saveReclamo(reclamo);;
		return reclamo.getNroReclamo();
	}
	

	public void eliminarReclamo(int nroReclamo) throws ReclamoException {
		Reclamo reclamo = buscarReclamo(nroReclamo);
		reclamoDAO.deleteReclamo(reclamo);
		//Borramos el tipoReclamo creado al agregar el reclamo 
		tipoReclamoDAO.deleteTipoReclamo(reclamo.getTipoReclamo());
	}
	
	public void modificarReclamo(int nroReclamo, int codigo, String piso, String numero, String documento, String ubicacion, String descripcion, String descripcionTipoReclamo) throws ReclamoException, EdificioException, PersonaException, UnidadException {
	    // Validación de parámetros de entrada
	    if (documento == null || documento.isEmpty() || piso == null || numero == null || ubicacion == null || descripcion == null || descripcionTipoReclamo == null) {
	        throw new IllegalArgumentException("Los parámetros no pueden ser nulos o vacíos.");
	    }

	    // Buscar el reclamo existente y las entidades relacionadas
	    Reclamo reclamo = buscarReclamo(nroReclamo);
	    Edificio edificio = buscarEdificio(codigo);
        Unidad unidad = buscarUnidad(codigo, piso, numero);
        Persona usuario = buscarPersona(documento);
	        
	    // Crear o reutilizar el TipoReclamo según la descripción
        TipoReclamo tipoReclamoExistente = reclamo.getTipoReclamo();
        	if (!tipoReclamoExistente.getDescripcion().equals(descripcionTipoReclamo)) {
	            // Solo crear un nuevo tipo si la descripción ha cambiado
	            TipoReclamo nuevoTipoReclamo = new TipoReclamo(descripcionTipoReclamo);
	            tipoReclamoDAO.saveTipoReclamo(nuevoTipoReclamo);
	            // Actualizar el reclamo modificado con el nuevo tipo
	            reclamo.setTipoReclamo(nuevoTipoReclamo);
	        } else {
	            // Mantener el tipo existente
	            reclamo.setTipoReclamo(tipoReclamoExistente);
	        }

	    // Crear el reclamo modificado y actualizarlo en la base de datos
	    Reclamo reclamoModificado = new Reclamo(usuario, edificio, ubicacion, descripcion, unidad, reclamo.getTipoReclamo());
        reclamoDAO.updateReclamoByID(nroReclamo, reclamoModificado);
	        
	        // Si se ha creado un nuevo TipoReclamo, se puede eliminar el anterior si es necesario
	        if (!tipoReclamoExistente.equals(reclamo.getTipoReclamo())) {
	            tipoReclamoDAO.deleteTipoReclamo(tipoReclamoExistente);
	        }
	}
	
	public void agregarImagenAReclamo(int nroReclamo, Imagen imagen) throws ReclamoException {
		Reclamo reclamo = buscarReclamo(nroReclamo);
		reclamo.agregarImagen(imagen);
	}
	
	public void cambiarEstado(int nroReclamo, Estado estado) throws ReclamoException {
		Reclamo reclamo = buscarReclamo(nroReclamo);
		reclamo.cambiarEstado(estado);
	}
	
	public Estado consultarEstado(int nroReclamo) throws ReclamoException {
		Reclamo reclamo = buscarReclamo(nroReclamo);
		return reclamo.getEstado();
	}
	
	public List<ReclamoView> listarReclamosPorDuenio(String documento) throws PersonaException{
		Persona persona = buscarPersona(documento);
	    List<Unidad> unidadesPersonaEsDuenio = persona.getUnidadesDuenios();
	    List<Reclamo> reclamosXPersona = reclamoDAO.findByPersona(persona);

	    // Convertir la lista de unidades a un Set para mejorar la búsqueda
	    Set<Unidad> unidadesSet = new HashSet<>(unidadesPersonaEsDuenio);

	    // Filtrar reclamos usando Streams
	    List<ReclamoView> reclamosXDuenio = reclamosXPersona.stream()
	        .filter(reclamo -> unidadesSet.contains(reclamo.getUnidad()))
	        .map(Reclamo::toView)
	        .collect(Collectors.toList());

	    return reclamosXDuenio;
	}
	
	public List<ReclamoView> listarReclamosPorInquilino(String documento) throws PersonaException{
		Persona persona = buscarPersona(documento);
		List<Unidad> unidadesPersonaEsInquilino = persona.getUnidadesInquilinos();
	    List<Reclamo> reclamosXPersona = reclamoDAO.findByPersona(persona);

	    // Convertir la lista de unidades a un Set para mejorar la búsqueda
	    Set<Unidad> unidadesSet = new HashSet<>(unidadesPersonaEsInquilino);

	    // Filtrar reclamos usando Streams
	    List<ReclamoView> reclamosXInquilino = reclamosXPersona.stream()
	        .filter(reclamo -> unidadesSet.contains(reclamo.getUnidad()))
	        .map(Reclamo::toView)
	        .collect(Collectors.toList());

	    return reclamosXInquilino;
	}
	
	public List<ReclamoView> listarReclamosPorHabitante(String documento) throws PersonaException {
	    Persona persona = buscarPersona(documento);
	    List<Unidad> unidadesPersonaEsHabitante = persona.getUnidadesHabitantes();
	    List<Reclamo> reclamosXPersona = reclamoDAO.findByPersona(persona);

	    // Convertir la lista de unidades a un Set para mejorar la búsqueda
	    Set<Unidad> unidadesSet = new HashSet<>(unidadesPersonaEsHabitante);

	    // Filtrar reclamos usando Streams
	    List<ReclamoView> reclamosXHabitante = reclamosXPersona.stream()
	        .filter(reclamo -> unidadesSet.contains(reclamo.getUnidad()))
	        .map(Reclamo::toView)
	        .collect(Collectors.toList());

	    return reclamosXHabitante;
	}
	
	public List<Reclamo> listarReclamosPorEdificio(int codigo) throws EdificioException{
		Edificio edificio = buscarEdificio(codigo);
		return reclamoDAO.findByEdificio(edificio);
	}
	
	public List<ReclamoView> filtrarReclamosDeZonasComunesXEdificio(int codigo) throws EdificioException {
	    return listarReclamosPorEdificio(codigo).stream()
	            .filter(reclamo -> reclamo.getUbicacion() != null)
	            .map(Reclamo::toView) // Convierte a ReclamoView
	            .collect(Collectors.toList());
	}
}
