package api_marketplace.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import api_marketplace.model.Pedido;
import api_marketplace.model.Usuario;
import api_marketplace.model.Endereco;

import api_marketplace.repository.PedidoRepository;
import api_marketplace.repository.UsuarioRepository;
import api_marketplace.repository.EnderecoRepository;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final EnderecoRepository enderecoRepository;
    private final UsuarioRepository usuarioRepository;

    public PedidoService(
            PedidoRepository pedidoRepository,
            EnderecoRepository enderecoRepository,
            UsuarioRepository usuarioRepository) {

        this.pedidoRepository = pedidoRepository;
        this.enderecoRepository = enderecoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional(readOnly = true)
    public List<Pedido> listarPedidos() {
        return pedidoRepository.findAll();
    }

    @Transactional
    public Pedido registrarPedido(Pedido pedido) {

        // Validar se o usuário foi informado
        if (pedido.getUsuario() == null ||
                pedido.getUsuario().getId() == null) {
            throw new IllegalArgumentException(
                    "É necessário informar um usuário!");
        }

        // Buscar usuário no banco
        Long usuarioId = pedido.getUsuario().getId();

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Usuário não existe ou identificador informado está incorreto!"));

        // Validar se o endereço foi informado
        if (pedido.getEndereco() == null ||
                pedido.getEndereco().getId() == null) {
            throw new IllegalArgumentException(
                    "É necessário informar um endereço!");
        }

        // Buscar endereço no banco
        Long enderecoId = pedido.getEndereco().getId();

        Endereco endereco = enderecoRepository.findById(enderecoId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Endereço não existe ou identificador informado está incorreto!"));

        // Verificar se o endereço pertence ao usuário
        if (endereco.getUsuario() == null ||
                !endereco.getUsuario().getId().equals(usuario.getId())) {
            throw new IllegalArgumentException(
                    "O endereço não está associado a este cliente!");
        }

        // Associar as entidades recuperadas do banco
        pedido.setUsuario(usuario);
        pedido.setEndereco(endereco);

        // Registrar data e horário automaticamente
        pedido.setDataPedido(LocalDateTime.now());

        return pedidoRepository.save(pedido);
    }
}