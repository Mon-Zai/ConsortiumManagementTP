package ar.edu.uade.service;

import ar.edu.uade.model.Inquilino;

import java.util.ArrayList;
import java.util.Optional;

public interface InquilinoService {
    ArrayList<Inquilino> getAllInquilinos();
    Optional<Inquilino> getInquilinoByDocumento();
    Inquilino saveInquilino(Inquilino inquilino);
    boolean deleteInquilinoByDocumento(String documento);
}
