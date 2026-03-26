package ar.edu.uade.daos;

import ar.edu.uade.model.Habitante;
import ar.edu.uade.repository.HabitanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class HabitanteDAO {

    @Autowired
    HabitanteRepository habitanteRepository;
    public HabitanteDAO(){}

    public List<Habitante> getAllHabitantes(){
        return habitanteRepository.findAll();
    }


}
