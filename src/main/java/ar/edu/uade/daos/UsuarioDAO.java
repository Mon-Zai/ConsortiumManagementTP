package ar.edu.uade.daos;

import ar.edu.uade.model.Usuario;
import ar.edu.uade.repository.UsuarioRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class UsuarioDAO {
    private final UsuarioRepository usuarioRepository;

    public UsuarioDAO(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }
    public List<Usuario> getAllUsers()
    {
        return  usuarioRepository.findAll();
    }
    public  Optional<Usuario> getUserById(int id)
    {
        return usuarioRepository.findById(id);
    }
    public Optional<Usuario> getUsuarioByDocumento(String documento)
    {
        return usuarioRepository.findByDocumento(documento);
    }
    public void saveUser(Usuario usuario)
    {
        usuarioRepository.save(usuario);
    }
    public void deleteUser(Usuario usuario)
    {
        usuarioRepository.delete(usuario);
    }


}
