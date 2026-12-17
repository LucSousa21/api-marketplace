
package api_marketplace.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import api_marketplace.model.Endereco;
import api_marketplace.model.Usuario;
import api_marketplace.repository.EnderecoRepository;
import api_marketplace.repository.UsuarioRepository;

@Service
public class EnderecoService {

    private final EnderecoRepository enderecoRepository;
    private final UsuarioRepository usuarioRepository;

    public EnderecoService(
        EnderecoRepository enderecoRepository,
        UsuarioRepository usuarioRepository
    ) {
        this.enderecoRepository = enderecoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public Endereco cadastrarEndereco(Endereco endereco) {

        if (endereco.getUsuario() == null ||
            endereco.getUsuario().getId() == null) {
            throw new IllegalArgumentException(
                "É necessário informar um usuário para cadastrar o endereço!"
            );
        }

        Long usuarioId = endereco.getUsuario().getId();

        Usuario usuario = usuarioRepository.findById(usuarioId)
            .orElseThrow(() -> new IllegalArgumentException(
                "O usuário informado não existe!"
            ));

        endereco.setUsuario(usuario);

        return enderecoRepository.save(endereco);
    }

    @Transactional(readOnly = true)
    public List<Endereco> listarEnderecos() {
        return enderecoRepository.findAll();
    }

    public Endereco buscarEnderecoPorId(Long id) {
        return enderecoRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException(
                "Endereço não encontrado!"
            ));
    }
}
