package api_marketplace.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import api_marketplace.model.Estoque;
import api_marketplace.model.MovimentacaoEstoque;
import api_marketplace.model.Produto;
import api_marketplace.repository.EstoqueRepository;
import api_marketplace.repository.MovimentacaoEstoqueRepository;
import api_marketplace.repository.ProdutoRepository;

@Service
public class EstoqueService {

    private final EstoqueRepository estoqueRepository;
    private final ProdutoRepository produtoRepository;
    private final MovimentacaoEstoqueRepository movimentacaoRepository;

    public EstoqueService(
        EstoqueRepository estoqueRepository,
        ProdutoRepository produtoRepository,
        MovimentacaoEstoqueRepository movimentacaoRepository
    ) {
        this.estoqueRepository = estoqueRepository;
        this.produtoRepository = produtoRepository;
        this.movimentacaoRepository = movimentacaoRepository;
    }

    @Transactional
    public Estoque cadastrarEstoque(Estoque estoque) {
        
        if (estoque.getQuantidade() == null ||
            estoque.getQuantidade() < 0) {

            throw new IllegalArgumentException(
                "Quantidade inválida para o estoque!"
            );
        }

        if (estoque.getProduto() == null ||
            estoque.getProduto().getId() == null ||
            !produtoRepository.existsById(estoque.getProduto().getId())) {

            throw new IllegalArgumentException(
                "O produto informado não existe!"
            );
        }

        // Pega o id do objeto Produto
        Long produtoId = estoque.getProduto().getId();

        // Realiza a busca desse produto pelo Id
        Produto produto = produtoRepository.findById(produtoId)        
            .orElseThrow(() -> new IllegalArgumentException(
                "O usuário informado não existe!"
            ));

        // Verificar se o produto está ativo
        if (!produto.isAtivo()) {
        
            throw new IllegalArgumentException(
                "O produto não está ativo!"
            );
        }

        // 1. Salvar o estoque
        Estoque estoqueSalvo = estoqueRepository.save(estoque);

        // 2. Registrar a entrada inicial, se houver quantidade
        if (estoqueSalvo.getQuantidade() > 0) {

            MovimentacaoEstoque movimentacao = new MovimentacaoEstoque(
                "ENTRADA",
                estoqueSalvo.getQuantidade(),
                LocalDateTime.now(),
                estoqueSalvo
            );

            movimentacaoRepository.save(movimentacao);
        }

        return estoqueSalvo;
    }
}
