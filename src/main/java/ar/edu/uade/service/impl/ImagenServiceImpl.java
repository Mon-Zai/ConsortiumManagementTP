package ar.edu.uade.service.impl;

import ar.edu.uade.daos.ImagenDAO;
import ar.edu.uade.daos.ReclamoDAO;
import ar.edu.uade.model.Imagen;
import ar.edu.uade.model.Reclamo;
import ar.edu.uade.service.ImagenService;
import ar.edu.uade.exceptions.ImagenException;
import ar.edu.uade.exceptions.ReclamoException;
import org.springframework.stereotype.Service;
import ar.edu.uade.views.ImagenView;

import java.util.List;
import java.util.Optional;

@Service
public class ImagenServiceImpl implements ImagenService {

private final ImagenDAO imagenDAO;
private final ReclamoDAO reclamoDAO;

ImagenServiceImpl(ImagenDAO imagenDAO, ReclamoDAO reclamoDAO) {
    this.imagenDAO = imagenDAO;
    this.reclamoDAO = reclamoDAO;
}
    @Override
    public List<Imagen> getAllImagenes() {
        return imagenDAO.getAllImagenes();
    }

    @Override
    public List<Imagen> getImagenesByReclamo(int reclamo) throws ReclamoException {
        return imagenDAO.getImagenReclamo(reclamo);

    }

    @Override
    public ImagenView getImagenByID(int id) throws ImagenException {
        Optional<Imagen> imagenOptional = imagenDAO.getImagenByNumero(id);
        if(imagenOptional.isEmpty())
        {
            throw new ImagenException("No existe ninguna imagen con el id");
        }
        return imagenOptional.get().toView();
    }

    @Override
    public Imagen addImagen(Reclamo reclamo, Imagen imagen) throws ImagenException {
       imagenDAO.saveImagen(imagen);
       Optional<Imagen> imagenOptional = imagenDAO.getImagenByNumero(imagen.getNumero());
       if(imagenOptional.isEmpty())
       {
           throw new ImagenException("Error al cargar la imagen");
       }
       return imagenOptional.get();
    }

    @Override
    public void deleteImagenByID(int id) throws ImagenException {
        Imagen i;
        try{
            i=imagenDAO.getImagenByNumero(id).get();
            imagenDAO.deleteImagen(i);
        }
        catch(Exception e){
            throw new ImagenException("No se encuentra esta imagen");
        }


    }
}
