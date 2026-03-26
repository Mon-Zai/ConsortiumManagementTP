package ar.edu.uade.daos;

import ar.edu.uade.model.Duenio;
import ar.edu.uade.repository.DuenioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DuenioDAO {

    @Autowired
    DuenioRepository duenioRepository;
    public DuenioDAO(){}

    public List<Duenio> getAllDuenios(){
        return duenioRepository.findAll();
    }

}
