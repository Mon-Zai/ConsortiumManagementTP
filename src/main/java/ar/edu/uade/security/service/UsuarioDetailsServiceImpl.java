package ar.edu.uade.security.service;


import ar.edu.uade.daos.UsuarioDAO;
import ar.edu.uade.model.Rol;
import ar.edu.uade.model.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UsuarioDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UsuarioDAO usuarioDAO;

    @Override
    public UserDetails loadUserByUsername(String documento) throws UsernameNotFoundException {
        // Cargar el usuario desde la base de datos
        Usuario usuario = usuarioDAO.getUsuarioByDocumento(documento)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario  No Encontrado"));

        // Obtener los roles del usuario
        Set<Rol> roles = usuario.getRoles();

        // Convertir roles a GrantedAuthority
        List<GrantedAuthority> authorities = roles.stream()
                .map(role -> new SimpleGrantedAuthority(role.name()))
                .collect(Collectors.toList());

        // Retornar el UserDetails
        return new org.springframework.security.core.userdetails.User(
                usuario.getPersona().getDocumento(), // Nombre de usuario
                usuario.getPassword(), // Contraseña (debe estar encriptada)
                authorities // Lista de autoridades (roles)
        );
    }
}