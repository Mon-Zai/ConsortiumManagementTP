package ar.edu.uade.controller;

import ar.edu.uade.dtos.AuthDTO;
import ar.edu.uade.dtos.UsuarioDTO;
import ar.edu.uade.exceptions.UsuarioException;
import ar.edu.uade.security.service.JwtServiceImpl;
import ar.edu.uade.security.service.UsuarioDetailsServiceImpl;
import ar.edu.uade.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UsuarioService usuarioService;

    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    /*
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private UsuarioDetailsServiceImpl usuarioDetailsService;
    @Autowired
    private JwtServiceImpl jwtService;
    */
    @PostMapping("/login")
    /*
    public ResponseEntity<AuthDTO> createToken(@RequestBody UsuarioDTO usuarioDTO)
    {
        try
        {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(usuarioDTO.getDocumento(), usuarioDTO.getPassword()));
        }catch (Exception e)
        {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        final UserDetails userDetails = usuarioDetailsService.loadUserByUsername(usuarioDTO.getDocumento());
        final String jwtToken =jwtService.generateToken(userDetails);
        return ResponseEntity.ok(new AuthDTO(jwtToken));
    }
     */
    public ResponseEntity<AuthDTO> createToken(@RequestBody UsuarioDTO usuarioDTO) throws UsuarioException
    {
        AuthDTO authDTO = usuarioService.authenticateUsuario(usuarioDTO);
        return ResponseEntity.ok(authDTO);
    }
}
