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

    // Cadastrar endereço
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

    // Listar endereços
    @Transactional(readOnly = true)
    public List<Endereco> listarEnderecos() {
        return enderecoRepository.findAll();
    }

    // Buscar endereço por ID
    @Transactional(readOnly = true)
    public Endereco buscarEnderecoPorId(Long id) {

        return enderecoRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException(
                "Endereço não encontrado!"
            ));
    }

    // Atualizar endereço
    @Transactional
    public Endereco atualizarEndereco(Long id, Endereco dadosAtualizados) {

        Endereco endereco = enderecoRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException(
                "Endereço não encontrado!"
            ));

        endereco.setCep(dadosAtualizados.getCep());
        endereco.setLogradouro(dadosAtualizados.getLogradouro());
        endereco.setNumero(dadosAtualizados.getNumero());
        endereco.setComplemento(dadosAtualizados.getComplemento());
        endereco.setBairro(dadosAtualizados.getBairro());
        endereco.setCidade(dadosAtualizados.getCidade());
        endereco.setEstado(dadosAtualizados.getEstado());

        return enderecoRepository.save(endereco);
    }

    // Deletar endereço
    @Transactional
    public void deletarEndereco(Long id) {

        Endereco endereco = enderecoRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException(
                "Endereço não encontrado!"
            ));

        enderecoRepository.delete(endereco);
    }
}