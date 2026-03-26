package ar.edu.uade.service;

import ar.edu.uade.model.Imagen;
import ar.edu.uade.model.Reclamo;
import ar.edu.uade.exceptions.ImagenException;
import ar.edu.uade.exceptions.ReclamoException;
import ar.edu.uade.views.ImagenView;

import java.util.List;

public interface ImagenService {
    List<Imagen> getAllImagenes();
    List<Imagen> getImagenesByReclamo(int reclamo) throws ReclamoException;
    ImagenView getImagenByID(int id) throws ImagenException;
    Imagen addImagen(Reclamo reclamo, Imagen imagen) throws ImagenException;
    void deleteImagenByID(int id)throws ImagenException;
}
