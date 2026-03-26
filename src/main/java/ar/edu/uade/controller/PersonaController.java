package ar.edu.uade.controller;

import java.util.ArrayList;
import java.util.List;

import ar.edu.uade.dtos.PersonaDTO;
import ar.edu.uade.exceptions.ReclamoException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import ar.edu.uade.model.Persona;
import ar.edu.uade.service.PersonaService;
import ar.edu.uade.exceptions.PersonaException;
import ar.edu.uade.views.PersonaView;

@RestController
@RequestMapping("/api")
public class PersonaController  {
	
	private final PersonaService personaService;

    public PersonaController(PersonaService personaService) {
        this.personaService = personaService;
    }
	@GetMapping("/persona/all")
	public ResponseEntity<List<PersonaView>> getAllPersonas() {
			List<PersonaView> personas = personaService.getAllPersonas();
			return new ResponseEntity<>(personas, HttpStatus.OK);
	}

	@GetMapping("/persona/by/documento/{documento}")
    public ResponseEntity<PersonaView> getPrsonaByDocumento(@PathVariable String documento) throws PersonaException {
			PersonaView personaView = personaService.getPersonaByDocumento(documento);
            return new ResponseEntity<>(personaView, HttpStatus.OK);
    }
	
	@PostMapping("/create/persona")
	public ResponseEntity<String> createPersona(@RequestBody PersonaDTO personaDTO) throws PersonaException {
			personaService.savePersona(personaDTO);
			return new ResponseEntity<>(HttpStatus.OK);
	}
	@DeleteMapping("/delete/persona")
	public ResponseEntity<String> deletePersona(@RequestParam String documento) throws PersonaException, ReclamoException {
			personaService.deletePersonaByDocumento(documento);
			return new ResponseEntity<>(HttpStatus.OK);
	}

	
}