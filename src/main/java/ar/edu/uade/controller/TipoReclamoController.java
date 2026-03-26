package ar.edu.uade.controller;

import ar.edu.uade.model.TipoReclamo;
import ar.edu.uade.service.TipoReclamoService;
import ar.edu.uade.exceptions.TipoReclamoException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ar.edu.uade.views.TipoReclamoView;

import java.util.List;

@RestController
@RequestMapping("/api/tipoReclamo")
public class TipoReclamoController {
    public final TipoReclamoService tipoReclamoService;

    public TipoReclamoController(TipoReclamoService tipoReclamoService) {
        this.tipoReclamoService = tipoReclamoService;
    }
    @GetMapping("/all")
    public ResponseEntity<List<TipoReclamoView>> getAllTipoReclamos() {
        List<TipoReclamoView> tipoReclamos = tipoReclamoService.getAllTipoReclamos();
        return new ResponseEntity<>(tipoReclamos, HttpStatus.OK);
    }

    @GetMapping("/by/{id}")

    public ResponseEntity<TipoReclamoView> getTipoReclamoByID(@PathVariable int id) {
        try {
            TipoReclamoView tipoReclamo = tipoReclamoService.getTipoReclamoByID(id);
            return new ResponseEntity<>(tipoReclamo, HttpStatus.OK);
        } catch (TipoReclamoException e) {
            return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
        }
    }
    @PostMapping("/save")
    public ResponseEntity<Void> saveTipoReclamo(@RequestBody TipoReclamo reclamo) {
        try {
            tipoReclamoService.saveTipoReclamo(reclamo);
            return new ResponseEntity<>(HttpStatus.CREATED);
        } catch (TipoReclamoException e) {
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteTipoReclamoByID(@PathVariable int id) {
        try {
            tipoReclamoService.deleteTipoReclamoByID(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (TipoReclamoException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}