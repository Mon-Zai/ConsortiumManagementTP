package ar.edu.uade.controller;

import ar.edu.uade.dtos.UnidadDTO;
import ar.edu.uade.exceptions.ReclamoException;
import ar.edu.uade.service.UnidadService;
import ar.edu.uade.exceptions.EdificioException;
import ar.edu.uade.exceptions.PersonaException;
import ar.edu.uade.exceptions.UnidadException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ar.edu.uade.views.PersonaView;
import ar.edu.uade.views.UnidadView;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
@RestController
@RequestMapping("/api")
public class UnidadController {
    private final UnidadService unidadService;

    public UnidadController(UnidadService unidadService) {
        this.unidadService = unidadService;
    }

    @GetMapping("/unidad/all")
    public ResponseEntity<List<UnidadView>> getAllUnidades() {
        List<UnidadView> unidades = unidadService.getAllUnidades();
        return new ResponseEntity<>(unidades, HttpStatus.OK);
    }

    @GetMapping("/unidad/by/id/{id}")
    public ResponseEntity<UnidadView> getUnidadByID(@PathVariable int id) throws UnidadException {
            UnidadView unidad = unidadService.getUnidadByID(id);
            return new ResponseEntity<>(unidad, HttpStatus.OK);

    }
    @GetMapping("/unidad/personasAt")
    public ResponseEntity<List<PersonaView>> getPersonasByUnidad(@RequestParam int codigo, @RequestParam String piso, @RequestParam String numero, @RequestParam String filtro) throws UnidadException, EdificioException {
            List<PersonaView> personas = new ArrayList<>();
           if(filtro.contains("duenios"))
           {
               personas.addAll(unidadService.getDueniosByUnidad(codigo,piso,numero));
           }
           if(filtro.contains("inquilinos"))
           {
               personas.addAll(unidadService.getInquilinosByUnidad(codigo,piso,numero));

           }
           personas = personas
                    .stream()
                    .distinct()
                    .sorted(Comparator.comparing(PersonaView::getDocumento))
                    .toList();
            return new ResponseEntity<>(personas, HttpStatus.OK);
    }

    @GetMapping("/unidad/by/edificio/{codigo}")
    public ResponseEntity<List<UnidadView>> getUnidadesByEdificio(@PathVariable int codigo) throws EdificioException {
            List<UnidadView> unidades = unidadService.getUnidadesByEdificio(codigo);
            return new ResponseEntity<>(unidades, HttpStatus.OK);
    }

    @PostMapping("/create/OnEdificio/unidad")
    public ResponseEntity<Void> createUnidad(@RequestBody UnidadDTO unidadDTO) throws UnidadException, EdificioException {
            unidadService.createUnidad(unidadDTO);
            return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @DeleteMapping("/delete/unidad/{id}")
    public ResponseEntity<Void> deleteUnidadByID(@PathVariable int id) throws UnidadException, ReclamoException, EdificioException {
            unidadService.deleteUnidadByID(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PostMapping("/update/transfer/unidad")
    public ResponseEntity<Void> transferirUnidad(@RequestParam int codigo,
                                                 @RequestParam String piso,
                                                 @RequestParam String numero,
                                                 @RequestParam String documento) throws PersonaException, UnidadException, EdificioException {
            unidadService.transferirUnidad(codigo, piso, numero, documento);
            return new ResponseEntity<>(HttpStatus.OK);
    }

    @PostMapping("/update/add/duenio/unidad")
    public ResponseEntity<Void> agregarDuenioToUnidad(@RequestParam int codigo,
                                                      @RequestParam String piso,
                                                      @RequestParam String numero,
                                                      @RequestParam String documento) throws PersonaException, UnidadException, EdificioException {
            unidadService.agregarDuenioToUnidad(codigo, piso, numero, documento);
            return new ResponseEntity<>(HttpStatus.OK);
    }

    @PostMapping("/update/alquilar/unidad")
    public ResponseEntity<Void> alquilarUnidad(@RequestParam int codigo,
                                               @RequestParam String piso,
                                               @RequestParam String numero,
                                               @RequestParam String documento) throws PersonaException, UnidadException, EdificioException {
            unidadService.alquilarUnidad(codigo, piso, numero, documento);
            return new ResponseEntity<>(HttpStatus.OK);
    }

    @PostMapping("update/add/inquilino/unidad")
    public ResponseEntity<Void> agregarInquilinoUnidad(@RequestParam int codigo,
                                                       @RequestParam String piso,
                                                       @RequestParam String numero,
                                                       @RequestParam String documento) throws PersonaException, UnidadException, EdificioException {
            unidadService.agregarInquilinoUnidad(codigo, piso, numero, documento);
            return new ResponseEntity<>(HttpStatus.OK);
    }

    @PostMapping("/update/liberar/unidad")
    public ResponseEntity<Void> liberarUnidad(@RequestParam int codigo,
                                              @RequestParam String piso,
                                              @RequestParam String numero) throws UnidadException, EdificioException {
            unidadService.liberarUnidad(codigo, piso, numero);
            return new ResponseEntity<>(HttpStatus.OK);
    }

    @PostMapping("/update/habitar/unidad")
    public ResponseEntity<Void> habitarUnidad(@RequestParam int codigo,
                                              @RequestParam String piso,
                                              @RequestParam String numero) throws UnidadException, EdificioException {
            unidadService.habitarUnidad(codigo, piso, numero);
            return new ResponseEntity<>(HttpStatus.OK);
    }
    @GetMapping("/unidades/by/edificioAndPersona")
    public ResponseEntity<List<UnidadView>> getUnidadesByEdificioAndDocumento(
            @RequestParam int codigo,
            @RequestParam String documento) throws EdificioException, PersonaException{
        List<UnidadView> unidades = unidadService.getByEdificiosAndDocumento(codigo, documento);
        return ResponseEntity.ok(unidades);
    }
}

