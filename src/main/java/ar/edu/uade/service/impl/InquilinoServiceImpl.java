package ar.edu.uade.service.impl;

import ar.edu.uade.model.Inquilino;
import ar.edu.uade.service.InquilinoService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class InquilinoServiceImpl implements InquilinoService {
    @Override
    public ArrayList<Inquilino> getAllInquilinos() {
        return null;
    }

    @Override
    public Optional<Inquilino> getInquilinoByDocumento() {
        return Optional.empty();
    }

    @Override
    public Inquilino saveInquilino(Inquilino inquilino) {
        return null;
    }

    @Override
    public boolean deleteInquilinoByDocumento(String documento) {
        return false;
    }
}
