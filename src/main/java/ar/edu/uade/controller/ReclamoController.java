package ar.edu.uade.controller;

import ar.edu.uade.dtos.ImagenDTO;
import ar.edu.uade.dtos.ReclamoDTO;
import ar.edu.uade.exceptions.*;
import ar.edu.uade.model.Reclamo;
import ar.edu.uade.service.ImagenService;
import ar.edu.uade.service.ReclamoService;
import ar.edu.uade.utils.ReclamoFilter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ar.edu.uade.model.Estado;
import ar.edu.uade.views.ReclamoView;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.logging.Logger;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class ReclamoController {

    private final ReclamoService reclamoService;

    public ReclamoController(ReclamoService reclamoService) {
        this.reclamoService = reclamoService;
    }

    @GetMapping("/reclamo/all")
    public ResponseEntity<List<ReclamoView>> getAllReclamos() {
        List<ReclamoView> reclamos = reclamoService.getAllReclamos();
        return new ResponseEntity<>(reclamos, HttpStatus.OK);
    }

    @GetMapping("/reclamo/by/{nroReclamo}")
    public ResponseEntity<ReclamoView> getReclamoByID(@PathVariable int nroReclamo) throws ReclamoException {
            ReclamoView reclamo = reclamoService.reclamoPorNroReclamo(nroReclamo);
            return new ResponseEntity<>(reclamo, HttpStatus.OK);
    }

    @GetMapping("/reclamo/by/edificio/{codigo}")
    public ResponseEntity<List<ReclamoView>> getReclamosByEdificio(@PathVariable int codigo) throws ReclamoException, EdificioException {
            List<ReclamoView> reclamos = reclamoService.reclamosPorEdificio(codigo);
            return new ResponseEntity<>(reclamos, HttpStatus.OK);
    }

    @GetMapping("/reclamo/by/unidad")
    public ResponseEntity<List<ReclamoView>> getReclamosByUnidad(@RequestParam int codigo, @RequestParam String piso, @RequestParam String numero) throws UnidadException, EdificioException {
            List<ReclamoView> reclamos = reclamoService.reclamosPorUnidad(codigo, piso, numero);
            return new ResponseEntity<>(reclamos, HttpStatus.OK);
    }

    @GetMapping("/reclamo/by/persona")
    public ResponseEntity<List<ReclamoView>> getReclamosByPersona(@RequestParam String documento) throws PersonaException {
            List<ReclamoView> reclamos = reclamoService.reclamosPorPersona(documento);
            return new ResponseEntity<>(reclamos, HttpStatus.OK);
    }

    @PostMapping("/userDo/reclamo")
    public ResponseEntity<Integer> createReclamo(@RequestBody ReclamoDTO reclamoDTO) throws PersonaException, EdificioException, UnidadException, TipoReclamoException {
       int reclamoNro=     reclamoService.agregarReclamo(
                    reclamoDTO.getCodigo(),
                    reclamoDTO.getPiso(),
                    reclamoDTO.getNumero(),
                    reclamoDTO.getDocumento(),
                    reclamoDTO.getUbicacion(),
                    reclamoDTO.getDescripcion(),
                    reclamoDTO.getDescripcionTipoReclamo()
            );
            return new ResponseEntity<>(reclamoNro,HttpStatus.CREATED);
    }

    @PutMapping("/update/reclamo/{nroReclamo}")
    public ResponseEntity<Void> updateReclamo(@PathVariable int nroReclamo, @RequestBody ReclamoDTO reclamoDTO) throws PersonaException, ReclamoException, EdificioException, UnidadException, TipoReclamoException {
            reclamoService.modificarReclamo(
                    nroReclamo,
                    reclamoDTO.getCodigo(),
                    reclamoDTO.getPiso(),
                    reclamoDTO.getNumero(),
                    reclamoDTO.getDocumento(),
                    reclamoDTO.getUbicacion(),
                    reclamoDTO.getDescripcion(),
                    reclamoDTO.getDescripcionTipoReclamo()
            );
            return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/delete/reclamo/{nroReclamo}")
    public ResponseEntity<Void> deleteReclamoByID(@PathVariable int nroReclamo) throws ReclamoException {
            reclamoService.deleteReclamoByID(nroReclamo);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/reclamo/by/duenio")
    public ResponseEntity<List<ReclamoView>> getReclamosByDuenio(@RequestParam String documento) throws PersonaException {
            List<ReclamoView> reclamos = reclamoService.listarReclamosPorDuenio(documento);
            return new ResponseEntity<>(reclamos, HttpStatus.OK);
    }

    @GetMapping("/reclamo/by/inquilino")
    public ResponseEntity<List<ReclamoView>> getReclamosByInquilino(@RequestParam String documento) throws PersonaException {
            List<ReclamoView> reclamos = reclamoService.listarReclamosPorInquilino(documento);
            return new ResponseEntity<>(reclamos, HttpStatus.OK);
    }

    @GetMapping("/reclamo/by/habitante")
    public ResponseEntity<List<ReclamoView>> getReclamosByHabitante(@RequestParam String documento) throws PersonaException {
            List<ReclamoView> reclamos = reclamoService.listarReclamosPorHabitante(documento);
            return new ResponseEntity<>(reclamos, HttpStatus.OK);
    }

    @GetMapping("/reclamo/filtrar/zonas-comunes/{codigo}")
    public ResponseEntity<List<ReclamoView>> filtrarReclamosZonasComunes(@PathVariable int codigo) throws ReclamoException, EdificioException {
            List<ReclamoView> reclamos = reclamoService.filtrarReclamosDeZonasComunesXEdificio(codigo);
            return new ResponseEntity<>(reclamos, HttpStatus.OK);
    }

    @PostMapping("/userDo/add/reclamo/{nroReclamo}/imagen")
    public ResponseEntity<Void> agregarImagenAReclamo(@PathVariable int nroReclamo, @RequestBody ImagenDTO imagenDTO) throws ImagenException, ReclamoException {
            reclamoService.agregarImagenAReclamo(nroReclamo,imagenDTO);
            return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/update/reclamo/{nroReclamo}/estado")
    public ResponseEntity<Void> cambiarEstadoReclamo(@PathVariable int nroReclamo, @RequestParam String estado) throws ReclamoException {
            reclamoService.cambiarEstado(nroReclamo, estado);
            return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/reclamo/{nroReclamo}/estado")
    public ResponseEntity<Estado> consultarEstadoReclamo(@PathVariable int nroReclamo) throws ReclamoException {
            Estado estado = reclamoService.consultarEstado(nroReclamo);
            return new ResponseEntity<>(estado, HttpStatus.OK);
    }
    @PostMapping("/reclamo/filterBy/")
    public ResponseEntity<List<ReclamoView>> reclamosPor(@RequestBody ReclamoFilter reclamoFilter) throws ReclamoException, EdificioException, PersonaException, TipoReclamoException {
        Set<ReclamoView> reclamos = new HashSet<>();
        System.out.println("Filtro "+reclamoFilter);
        if(reclamoFilter.getDesde()!=null&&reclamoFilter.getHasta()!=null )
        {
            System.out.println("Filtrando entre fechas ");
            reclamos.addAll(reclamoService.reclamoEntreFechas(reclamoFilter.getDesde(),reclamoFilter.getHasta()));
        }
        else if(reclamoFilter.getDesde()!=null)
        {
            System.out.println("Filtrando desde");
            reclamos.addAll(reclamoService.reclamosDesde(reclamoFilter.getDesde()));
        }
        else if(reclamoFilter.getHasta()!=null)
        {
            System.out.println("Filtrando hasta");
            reclamos.addAll(reclamoService.reclamosHasta(reclamoFilter.getHasta()));
        }
        if(!reclamoFilter.getDocumento().isEmpty())
        {
            System.out.println("Filtrando por Documento");
            if(!reclamos.isEmpty())
            {
                reclamos = reclamos.stream()
                        .filter(reclamo -> reclamo.getUsuario().getDocumento().equals(reclamoFilter.getDocumento()))
                        .collect(Collectors.toSet());
            }
            else if(reclamoFilter.getDesde()!=null && reclamoFilter.getHasta()!=null )
            {
                reclamos.addAll(reclamoService.reclamosPorPersona(reclamoFilter.getDocumento()));
            }

        }
        else
        {
            if(reclamos.isEmpty() && reclamoFilter.getDesde()!=null&&reclamoFilter.getHasta()!=null )
            {
                reclamos.addAll(reclamoService.getAllReclamos());
            }
        }
        if(!reclamoFilter.getEstado().isEmpty())
        {
            System.out.println("Filtrando estado");
            if(!reclamos.isEmpty())
            {
                reclamos = reclamos.stream()
                        .filter(reclamo -> reclamo.getEstado().name().equals(reclamoFilter.getEstado()))
                        .collect(Collectors.toSet());
            }
            else
            {
                reclamos.addAll(reclamoService.reclamosPorEstado(reclamoFilter.getEstado()));
            }
        }
        if(!reclamoFilter.getTipo().isEmpty())
        {
            System.out.println("Filtrando tipo");
            if(!reclamos.isEmpty())
            {
                reclamos = reclamos.stream()
                    .filter(reclamo -> reclamo.getTipoReclamo().getDescripcion().equals(reclamoFilter.getEstado()))
                    .collect(Collectors.toSet());
            }
            else
            {
                reclamos.addAll(reclamoService.reclamosPorTipo(reclamoFilter.getTipo()));
            }
        }
        if(!reclamoFilter.getEdificio().isEmpty())
        {
            int codigo= Integer.parseInt(reclamoFilter.getEdificio());
            System.out.println("Filtrando edificio");
            if(!reclamos.isEmpty())
            {
                reclamos = reclamos.stream()
                    .filter(reclamo -> reclamo.getEdificio().getCodigo()==codigo)
                    .collect(Collectors.toSet());
            }
            else
            {
                reclamos.addAll(reclamoService.reclamosPorEdificio(codigo));
            }
        }

        return new ResponseEntity<>(List.copyOf(reclamos), HttpStatus.OK);
    }
}
