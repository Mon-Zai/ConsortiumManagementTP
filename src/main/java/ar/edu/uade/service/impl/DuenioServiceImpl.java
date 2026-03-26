package ar.edu.uade.service.impl;

import ar.edu.uade.model.Duenio;
import ar.edu.uade.service.DuenioService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class DuenioServiceImpl implements DuenioService {

    @Override
    public ArrayList<Duenio> getAllDuenios() {
        return null;
    }

    @Override
    public Optional<Duenio> getDuenioByDocumento() {
        return Optional.empty();
    }

    @Override
    public Duenio saveDuenio(Duenio duenio) {
        return null;
    }

    @Override
    public boolean deleteDuenioByDocumento(String documento) {
        return false;
    }
}
