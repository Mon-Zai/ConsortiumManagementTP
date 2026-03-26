package ar.edu.uade.controller;


import ar.edu.uade.dtos.UsuarioDTO;
import ar.edu.uade.exceptions.PersonaException;
import ar.edu.uade.exceptions.UsuarioException;
import ar.edu.uade.service.UsuarioService;
import ar.edu.uade.views.UsuarioView;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UsuarioController {
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/public/usuario/register")
    public ResponseEntity<String> registerUsuario(@RequestBody UsuarioDTO usuarioDTO,@RequestParam String rol) throws PersonaException {
            usuarioService.registerUsuario(usuarioDTO, rol);
            return ResponseEntity.status(HttpStatus.CREATED).body("Usuario registrado exitosamente");
    }

    @GetMapping("/usuario/all")
    public ResponseEntity<List<UsuarioView>> getAllUsuarios() {
        List<UsuarioView> usuarios = usuarioService.getAllUsuarios();
        return ResponseEntity.ok(usuarios);
    }

    @GetMapping("/usuario/by/id/{id}")
    public ResponseEntity<UsuarioView> getUsuarioById(@PathVariable int id) {
            UsuarioView usuario = usuarioService.getUserById(id);
            return ResponseEntity.ok(usuario);
    }

    @GetMapping("/usuario/by/documento/documento")
    public ResponseEntity<UsuarioView> getUsuarioByDocumento(@RequestParam String documento) {
            UsuarioView usuario = usuarioService.getUsuarioByDocumento(documento);
            return ResponseEntity.ok(usuario);
    }
    @GetMapping("/usuario/admin")
    public ResponseEntity<Boolean> getUsuarioIsAdmin(@RequestParam String documento, @RequestParam String rol) {
        Boolean isAdmin = usuarioService.getIsRol(documento,rol);
        return ResponseEntity.ok(isAdmin);
    }

    @DeleteMapping("/delete/usuario/{documento}")
    public ResponseEntity<String> deleteUsuario(@PathVariable String documento) {
            usuarioService.deleteUsuario(documento);
            return ResponseEntity.ok("Usuario eliminado exitosamente");
    }

    @PostMapping("/public/usuario/become-admin")
    public ResponseEntity<String> becomeAdmin(@RequestBody UsuarioDTO usuarioDTO) {
            usuarioService.becomeAdmin(usuarioDTO);
            return ResponseEntity.ok("El usuario ahora es administrador");
    }

}

