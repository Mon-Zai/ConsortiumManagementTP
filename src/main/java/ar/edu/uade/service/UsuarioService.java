package ar.edu.uade.service;

import ar.edu.uade.dtos.AuthDTO;
import ar.edu.uade.dtos.UsuarioDTO;
import ar.edu.uade.exceptions.PersonaException;
import ar.edu.uade.exceptions.UsuarioException;
import ar.edu.uade.views.UsuarioView;

import java.util.List;

public interface UsuarioService {
    void registerUsuario(UsuarioDTO usuarioDTO,String rol) throws UsuarioException, PersonaException;
    List<UsuarioView> getAllUsuarios();
    void deleteUsuario(String documento) throws UsuarioException;
    UsuarioView getUserById(int id) throws UsuarioException;
    UsuarioView getUsuarioByDocumento(String documento) throws  UsuarioException;
    void becomeAdmin(UsuarioDTO usuarioDTO) throws  UsuarioException;
    boolean getIsRol(String documento, String rol) throws  UsuarioException;
    AuthDTO authenticateUsuario(UsuarioDTO usuarioDTO) throws UsuarioException;

}
