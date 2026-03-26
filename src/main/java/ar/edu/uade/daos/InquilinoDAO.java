package ar.edu.uade.daos;

import ar.edu.uade.model.Inquilino;
import ar.edu.uade.repository.InquilinoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class InquilinoDAO {
    @Autowired
    InquilinoRepository inquilinoRepository;
    public InquilinoDAO(){}
    public List<Inquilino> getAllInquiinos(){
        return inquilinoRepository.findAll();
    }


}
