package ar.edu.uade.controller;

import ar.edu.uade.dtos.EdificioDTO;
import ar.edu.uade.exceptions.ReclamoException;
import ar.edu.uade.exceptions.UnidadException;
import ar.edu.uade.service.EdificioService;
import ar.edu.uade.exceptions.EdificioException;
import ar.edu.uade.exceptions.PersonaException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ar.edu.uade.views.EdificioView;
import ar.edu.uade.views.PersonaView;

import java.util.*;

@RestController
@RequestMapping("/api")
public class EdificioController {

    private final EdificioService edificioService;

    public EdificioController(EdificioService edificioService) {
        this.edificioService = edificioService;
    }

    @GetMapping("/edificio/all")
    public ResponseEntity<List<EdificioView>> getAllEdificios() {
        List<EdificioView> edificios = edificioService.getAllEdificios();
        return new ResponseEntity<>(edificios, HttpStatus.OK);
    }

    @GetMapping("/edificio/by/{id}")
    public ResponseEntity<EdificioView> getEdificioByID(@PathVariable int id) throws EdificioException {
            EdificioView edificio = edificioService.getEdificioByID(id);
            return new ResponseEntity<>(edificio, HttpStatus.OK);
    }

    @GetMapping("/edificio/by/persona")
    public ResponseEntity<List<EdificioView>> getEdificiosByPersona(@RequestParam String documento,@RequestParam String filtro) throws PersonaException {
            Set<EdificioView> edificios = new HashSet<>();
            if(filtro.isEmpty())
            {
                edificios.addAll(edificioService.getEdificiosByPersona(documento));
            }
            else {
                if(filtro.contains("duenio"))
                {
                    edificios.addAll(edificioService.getEdificiosByDuenio(documento));
                }
                if (filtro.contains("inquilino")) {
                    edificios.addAll(edificioService.getEdificiosByInquilino(documento));
                }
                if(filtro.contains("habitante"))
                {
                    edificios.addAll(edificioService.getEdificiosByHabitante(documento));
                }

            }
            return new ResponseEntity<>(List.copyOf(edificios), HttpStatus.OK);
    }
    @GetMapping("/edificio/personasAt")
    public ResponseEntity<List<PersonaView>> getPersonasAtEdificio(@RequestParam int codigoEdificio, @RequestParam String filtro) throws EdificioException {

            Set<PersonaView> personas = new HashSet<>();
            if(filtro.contains("duenios"))
            {
                personas.addAll(edificioService.getAllDueniosFromEdificio(codigoEdificio));
            }
            if (filtro.contains("inquilinos")) {
                personas.addAll(edificioService.getAllInquilinosFromEdificio(codigoEdificio));

            }
            if(filtro.contains("habitantes"))
            {
                personas.addAll(edificioService.getAllHabitantesFromEdificio(codigoEdificio));

            }
            return new ResponseEntity<>(List.copyOf(personas), HttpStatus.OK);
    }
    @PostMapping("/create/edificio")
    public ResponseEntity<Void> createEdificio(@RequestBody EdificioDTO edificioDTO) throws EdificioException {
            edificioService.createEdificio(edificioDTO);
            return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @DeleteMapping("/delete/edificio/{id}")
    public ResponseEntity<Void> deleteEdificioByID(@PathVariable int id) throws EdificioException, ReclamoException, UnidadException {
            edificioService.deleteEdificioByID(id);
            return new ResponseEntity<>(HttpStatus.OK);
    }
}