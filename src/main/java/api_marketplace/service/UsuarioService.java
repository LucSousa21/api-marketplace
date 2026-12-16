package api_marketplace.service;

import org.springframework.stereotype.Service;
import java.util.List;
import api_marketplace.model.Usuario;
import api_marketplace.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario cadastrar(Usuario usuario) {

        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new IllegalArgumentException("E-mail já cadastrado!");
        }

        if (usuarioRepository.existsByTelefone(usuario.getTelefone())) {
            throw new IllegalArgumentException("Telefone já cadastrado!");
        }

        return usuarioRepository.save(usuario);
    }

    public List<Usuario> listarUsuarios(){
        return usuarioRepository.findAll();
    }
}