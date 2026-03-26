package ar.edu.uade.service;

import ar.edu.uade.model.Habitante;

import java.util.ArrayList;
import java.util.Optional;

public interface HabitanteService {
    ArrayList<Habitante> getAllHabitantes();
    Optional<Habitante> getHabitanteByDocumento();
    Habitante saveHabitante(Habitante habitante);
    boolean deleteHabitanteByDocumento(String id);
}
