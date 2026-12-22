
package api_marketplace.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import api_marketplace.model.Usuario;
import api_marketplace.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    // Cadastrar usuário
    public Usuario cadastrarUsuarios(Usuario usuario) {

        if (usuarioRepository.existsByEmail(usuario.getEmail())) {
            throw new IllegalArgumentException("E-mail já cadastrado!");
        }

        if (usuarioRepository.existsByTelefone(usuario.getTelefone())) {
            throw new IllegalArgumentException("Telefone já cadastrado!");
        }

        return usuarioRepository.save(usuario);
    }

    // Listar usuários
    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    // Atualizar usuário
    @Transactional
    public Usuario atualizarUsuario(Long id, Usuario dadosAtualizados) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() ->
                    new IllegalArgumentException("Usuário não encontrado!")
                );

        if (usuarioRepository.existsByEmail(dadosAtualizados.getEmail())
                && !usuario.getEmail().equals(dadosAtualizados.getEmail())) {
            throw new IllegalArgumentException("E-mail já cadastrado!");
        }

        if (usuarioRepository.existsByTelefone(dadosAtualizados.getTelefone())
                && !usuario.getTelefone().equals(dadosAtualizados.getTelefone())) {
            throw new IllegalArgumentException("Telefone já cadastrado!");
        }

        usuario.setNome(dadosAtualizados.getNome());
        usuario.setEmail(dadosAtualizados.getEmail());
        usuario.setTelefone(dadosAtualizados.getTelefone());

        return usuarioRepository.save(usuario);
    }

    // Deletar usuário
    @Transactional
    public void deletarUsuario(Long id) {

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() ->
                    new IllegalArgumentException("Usuário não encontrado!")
                );

        usuarioRepository.delete(usuario);
    }
}