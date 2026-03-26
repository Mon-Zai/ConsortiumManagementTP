package ar.edu.uade.service.impl;

import ar.edu.uade.model.Habitante;
import ar.edu.uade.service.HabitanteService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class HabitanteServiceImpl implements HabitanteService {
    @Override
    public ArrayList<Habitante> getAllHabitantes() {
        return null;
    }

    @Override
    public Optional<Habitante> getHabitanteByDocumento() {
        return Optional.empty();
    }

    @Override
    public Habitante saveHabitante(Habitante habitante) {
        return null;
    }

    @Override
    public boolean deleteHabitanteByDocumento(String id) {
        return false;
    }
}
