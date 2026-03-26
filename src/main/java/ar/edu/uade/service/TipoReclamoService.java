package ar.edu.uade.service;


import ar.edu.uade.model.TipoReclamo;
import ar.edu.uade.exceptions.TipoReclamoException;
import ar.edu.uade.views.TipoReclamoView;

import java.util.List;

public interface TipoReclamoService {
    List<TipoReclamoView> getAllTipoReclamos();
    TipoReclamoView getTipoReclamoByID(int id) throws TipoReclamoException;
    void saveTipoReclamo(TipoReclamo reclamo) throws TipoReclamoException;
    boolean deleteTipoReclamoByID(int id) throws TipoReclamoException;
}
