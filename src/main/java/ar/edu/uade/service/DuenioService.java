package ar.edu.uade.service;

import ar.edu.uade.model.Duenio;

import java.util.ArrayList;
import java.util.Optional;

public interface DuenioService {
    ArrayList<Duenio> getAllDuenios();
    Optional<Duenio> getDuenioByDocumento();
    Duenio saveDuenio(Duenio duenio);
    boolean deleteDuenioByDocumento(String documento);
}
