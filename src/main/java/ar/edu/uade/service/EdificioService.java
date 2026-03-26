package ar.edu.uade.service;


import ar.edu.uade.dtos.EdificioDTO;
import ar.edu.uade.exceptions.EdificioException;
import ar.edu.uade.exceptions.PersonaException;
import ar.edu.uade.exceptions.ReclamoException;
import ar.edu.uade.exceptions.UnidadException;
import ar.edu.uade.views.EdificioView;
import ar.edu.uade.views.PersonaView;

import java.util.List;

public interface EdificioService {
    public List<EdificioView> getAllEdificios();
    public EdificioView getEdificioByID(int id) throws EdificioException;
    public void createEdificio(EdificioDTO edificioDTO) throws EdificioException;
    public void deleteEdificioByID(int id) throws EdificioException, ReclamoException, UnidadException;
    public List<EdificioView> getEdificiosByPersona(String documento) throws PersonaException;
    public List<EdificioView> getEdificiosByDuenio(String documento) throws PersonaException;
    public List<EdificioView> getEdificiosByInquilino(String documento) throws PersonaException;
    public List<EdificioView> getEdificiosByHabitante(String documento) throws PersonaException;
    public List<PersonaView> getAllDueniosFromEdificio(int codigo)throws EdificioException;
    public List<PersonaView> getAllInquilinosFromEdificio(int codigo)throws EdificioException;
    public List<PersonaView> getAllHabitantesFromEdificio(int codigo)throws EdificioException;

}
