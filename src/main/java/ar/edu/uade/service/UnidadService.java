package ar.edu.uade.service;

import ar.edu.uade.dtos.UnidadDTO;
import ar.edu.uade.exceptions.EdificioException;
import ar.edu.uade.exceptions.PersonaException;
import ar.edu.uade.exceptions.ReclamoException;
import ar.edu.uade.exceptions.UnidadException;
import ar.edu.uade.views.PersonaView;
import ar.edu.uade.views.UnidadView;

import java.util.List;

public interface UnidadService {
    List<UnidadView> getAllUnidades();
    UnidadView getUnidadByID(int id) throws UnidadException;
    void createUnidad(UnidadDTO unidadDTO) throws UnidadException, EdificioException;
    void deleteUnidadByID(int id) throws UnidadException, EdificioException, ReclamoException;
    List<UnidadView> getUnidadesByEdificio(int codigo) throws EdificioException;
    List<PersonaView> getDueniosByUnidad(int codigo, String piso, String numero) throws UnidadException,EdificioException;
    List<PersonaView> getInquilinosByUnidad(int codigo, String piso, String numero) throws UnidadException, EdificioException;
    List<UnidadView> getByEdificiosAndDocumento(int codigo, String documento) throws EdificioException, PersonaException;
    void transferirUnidad(int codigo, String piso, String numero, String documento) throws UnidadException, PersonaException, EdificioException;
    void agregarDuenioToUnidad(int codigo, String piso, String numero, String documento) throws UnidadException, PersonaException, EdificioException;
    void alquilarUnidad(int codigo, String piso, String numero, String documento) throws UnidadException, EdificioException, PersonaException;
    void agregarInquilinoUnidad(int codigo, String piso, String numero, String documento) throws UnidadException, EdificioException, PersonaException;
    void liberarUnidad(int codigo, String piso, String numero) throws UnidadException, EdificioException;
    void habitarUnidad(int codigo, String piso, String numero) throws UnidadException, EdificioException;
}
