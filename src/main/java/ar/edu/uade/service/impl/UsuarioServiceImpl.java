package ar.edu.uade.service.impl;

import ar.edu.uade.daos.PersonaDAO;
import ar.edu.uade.daos.UsuarioDAO;
import ar.edu.uade.dtos.AuthDTO;
import ar.edu.uade.dtos.UsuarioDTO;
import ar.edu.uade.exceptions.PersonaException;
import ar.edu.uade.exceptions.UsuarioException;
import ar.edu.uade.model.Persona;
import ar.edu.uade.model.Rol;
import ar.edu.uade.model.Usuario;
import ar.edu.uade.security.service.JwtServiceImpl;
import ar.edu.uade.security.service.UsuarioDetailsServiceImpl;
import ar.edu.uade.service.UsuarioService;
import ar.edu.uade.views.UsuarioView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioServiceImpl implements UsuarioService {
    private final UsuarioDAO usuarioDAO;
    private  final PersonaDAO personaDAO;

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private UsuarioDetailsServiceImpl usuarioDetailsService;
    @Autowired
    private JwtServiceImpl jwtService;

    public UsuarioServiceImpl(UsuarioDAO usuarioDAO, PersonaDAO personaDAO) {
        this.usuarioDAO = usuarioDAO;
        this.personaDAO = personaDAO;
    }

    @Override
    public void registerUsuario(UsuarioDTO usuarioDTO, String rol) throws UsuarioException, PersonaException {
        Optional<Usuario> usuarioOptional= usuarioDAO.getUsuarioByDocumento(usuarioDTO.getDocumento());
        Optional<Persona> personaOptional = personaDAO.getPersonaByDocumento(usuarioDTO.getDocumento());
        if(usuarioOptional.isPresent())
        {
            throw new UsuarioException("El usuario ya existe");
        }
        if(personaOptional.isEmpty())
        {
            throw new PersonaException("Persona no encontrada");
        }
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        String encodedPassword = encoder.encode(usuarioDTO.getPassword());
        Usuario usuario = new Usuario(personaOptional.get(),encodedPassword);
        Rol defaultRol = Rol.valueOf(rol.toUpperCase());
        usuario.addRol(defaultRol);
        usuarioDAO.saveUser(usuario);
    }

    @Override
    public List<UsuarioView> getAllUsuarios() {
        return usuarioDAO.getAllUsers()
                .stream()
                .map(Usuario::toView)
                .toList();
    }

    @Override
    public void deleteUsuario(String documento) throws UsuarioException {
        Optional<Usuario> usuarioOptional = usuarioDAO.getUsuarioByDocumento(documento);
        if(usuarioOptional.isEmpty())
        {
            throw new UsuarioException("Usuario no encontrado");
        }
        Usuario usuario = usuarioOptional.get();
        usuario.setPersona(null);
        usuario.setRoles(new HashSet<>());
        usuarioDAO.saveUser(usuario);
        usuarioDAO.deleteUser(usuario);
    }

    @Override
    public UsuarioView getUserById(int id) throws UsuarioException {
        Optional<Usuario> usuarioOptional = usuarioDAO.getUserById(id);
        if(usuarioOptional.isEmpty())
        {
            throw new UsuarioException("Usuario no encontrado");
        }
        return usuarioOptional.get().toView();
    }

    @Override
    public UsuarioView getUsuarioByDocumento(String documento) throws UsuarioException {
        Optional<Usuario> usuarioOptional = usuarioDAO.getUsuarioByDocumento(documento);
        if(usuarioOptional.isEmpty())
        {
            throw new UsuarioException("Usuario no encontrado");
        }
        return  usuarioOptional.get().toView();
    }

    @Override
    public void becomeAdmin(UsuarioDTO usuarioDTO) throws UsuarioException{
        Optional<Usuario> usuarioOptional= usuarioDAO.getUsuarioByDocumento(usuarioDTO.getDocumento());
        if(usuarioOptional.isEmpty())
        {
            throw new UsuarioException("Usuario no encontrado");
        }
        Usuario usuario=usuarioOptional.get();
        usuario.addRol(Rol.ADMIN);
        usuarioDAO.saveUser(usuario);
    }

    @Override
    public boolean getIsRol(String documento, String rol ) throws UsuarioException {
        boolean isRole=false;
        Optional<Usuario> usuarioOptional= usuarioDAO.getUsuarioByDocumento(documento);
        if(usuarioOptional.isEmpty())
        {
            throw new UsuarioException("Usuario no encontrado");
        }
        if(usuarioOptional.get().getRoles().contains(Rol.valueOf(rol.toUpperCase())))
        {
            isRole=true;
        }
        return isRole;
    }

    @Override
    public AuthDTO authenticateUsuario(UsuarioDTO usuarioDTO) throws UsuarioException {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(usuarioDTO.getDocumento(), usuarioDTO.getPassword())
            );
            final UserDetails userDetails = usuarioDetailsService.loadUserByUsername(usuarioDTO.getDocumento());
            final String jwtToken = jwtService.generateToken(userDetails);
            return new AuthDTO(jwtToken);
        } catch (BadCredentialsException e) {
            throw new UsuarioException("Credenciales incorrectas");
        } catch (AuthenticationException e) {
            throw new UsuarioException("Error en la autenticación");
        }
    }
}
