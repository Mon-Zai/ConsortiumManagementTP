package ar.edu.uade.daos;

import java.util.List;
import java.util.Optional;

import ar.edu.uade.model.Reclamo;
import ar.edu.uade.repository.ImagenRepository;
import ar.edu.uade.repository.ReclamoRepository;
import ar.edu.uade.exceptions.ReclamoException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import ar.edu.uade.model.Imagen;
@Component
public class ImagenDAO {
	@Autowired
	ImagenRepository imagenRepository;
	@Autowired
	ReclamoRepository reclamoRepository;
	
	public List<Imagen> getAllImagenes(){
		return imagenRepository.findAll();
	}
	
	public Optional<Imagen> getImagenByNumero(int numero) {
		return imagenRepository.findById(numero);
	}
	
	public void saveImagen(Imagen imagen) {
		imagenRepository.save(imagen);
	}

	public void deleteAllImagenes() {
	    imagenRepository.deleteAll();
	}

	public void deleteImagen(Imagen imagen) {
	    imagenRepository.delete(imagen);
	}

	public void updateImagenByID(int idImagen, Imagen imagenNueva)  {
		Imagen imagen = imagenRepository.findById(idImagen).get();
		imagen.setDireccion(imagenNueva.getDireccion());
		imagen.setTipo(imagenNueva.getTipo());
		imagenRepository.save(imagen);
	}

	public List<Imagen> getImagenReclamo(int idReclamo) throws ReclamoException {
		Optional<Reclamo> reclamo = reclamoRepository.findById(idReclamo);
		if(reclamo.isEmpty()) {
			throw new ReclamoException("El reclamo no existe");
		}
		else {
			return reclamo.get().getImagenes();
		}}
	}
