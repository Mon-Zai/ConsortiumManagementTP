package ar.edu.uade.service.impl;

import ar.edu.uade.daos.TipoReclamoDAO;
import ar.edu.uade.model.TipoReclamo;
import ar.edu.uade.service.TipoReclamoService;
import ar.edu.uade.exceptions.TipoReclamoException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ar.edu.uade.views.TipoReclamoView;

import java.util.List;
import java.util.Optional;

@Service
public class TipoReclamoServiceImpl implements TipoReclamoService {
    private TipoReclamoDAO tipoReclamoDAO;
    @Autowired
    public TipoReclamoServiceImpl(TipoReclamoDAO tipoReclamoDAO) {
        this.tipoReclamoDAO = tipoReclamoDAO;
    }

    @Override
    public List<TipoReclamoView> getAllTipoReclamos() {
        return tipoReclamoDAO.getAllTiposReclamo().stream()
                .map(tipoReclamo -> tipoReclamo.toView())
                .toList();

    }
    @Override
    public TipoReclamoView getTipoReclamoByID(int id) throws TipoReclamoException {
        Optional<TipoReclamo> tipoReclamoOptional = tipoReclamoDAO.getTipoReclamoByID(id);
        if(tipoReclamoOptional.isEmpty()){
            throw new TipoReclamoException("No existe un tipo reclamo con ese id");
        }
        return tipoReclamoOptional.get().toView();
    }

    @Override
    public void saveTipoReclamo(TipoReclamo reclamo) throws TipoReclamoException {
        Optional<TipoReclamo> tipoReclamoOptional = tipoReclamoDAO.getTipoReclamoByID(reclamo.getIdTipoReclamo());
        if(tipoReclamoOptional.isPresent()){
            throw new TipoReclamoException("Ya existe un tipo reclamo con ese id");
        }
        tipoReclamoDAO.saveTipoReclamo(reclamo);
    }

    @Override
    public boolean deleteTipoReclamoByID(int id) throws TipoReclamoException {
        Optional<TipoReclamo> tipoReclamoOptional = tipoReclamoDAO.getTipoReclamoByID(id);
        if(tipoReclamoOptional.isEmpty()){
            throw new TipoReclamoException("No existe un tipo reclamo con ese id");
        }
        tipoReclamoDAO.deleteTipoReclamo(tipoReclamoOptional.get());
        return true;
    }
}
