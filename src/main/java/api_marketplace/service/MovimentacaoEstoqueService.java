
package api_marketplace.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import api_marketplace.model.Estoque;
import api_marketplace.model.MovimentacaoEstoque;
import api_marketplace.repository.EstoqueRepository;
import api_marketplace.repository.MovimentacaoEstoqueRepository;

@Service
public class MovimentacaoEstoqueService {

    private final EstoqueRepository estoqueRepository;
    private final MovimentacaoEstoqueRepository movimentacaoRepository;

    public MovimentacaoEstoqueService(
        EstoqueRepository estoqueRepository,
        MovimentacaoEstoqueRepository movimentacaoRepository
    ) {
        this.estoqueRepository = estoqueRepository;
        this.movimentacaoRepository = movimentacaoRepository;
    }

    @Transactional
    public MovimentacaoEstoque registrarMovimentacao(
        MovimentacaoEstoque movimentacao
    ) {

        // 1. Validar a quantidade
        if (movimentacao.getQuantidade() == null ||
            movimentacao.getQuantidade() <= 0) {

            throw new IllegalArgumentException(
                "A quantidade da movimentação deve ser maior que zero!"
            );
        }

        // 2. Validar o tipo
        if (movimentacao.getTipo() == null ||
            (!movimentacao.getTipo().equalsIgnoreCase("ENTRADA") &&
             !movimentacao.getTipo().equalsIgnoreCase("SAIDA"))) {

            throw new IllegalArgumentException(
                "Tipo de movimentação inválido! Use ENTRADA ou SAIDA."
            );
        }

        // 3. Verificar se o estoque existe
        if (movimentacao.getEstoque() == null ||
            movimentacao.getEstoque().getId() == null) {

            throw new IllegalArgumentException(
                "O estoque informado é inválido!"
            );
        }

        Estoque estoque = estoqueRepository.findById(
            movimentacao.getEstoque().getId()
        ).orElseThrow(() ->
            new IllegalArgumentException("Estoque não encontrado!")
        );

        // 4. Atualizar o saldo
        if (movimentacao.getTipo().equalsIgnoreCase("ENTRADA")) {

            estoque.setQuantidade(
                estoque.getQuantidade() + movimentacao.getQuantidade()
            );

        } else {

            if (estoque.getQuantidade() < movimentacao.getQuantidade()) {
                throw new IllegalArgumentException(
                    "Não há quantidade suficiente no estoque!"
                );
            }

            estoque.setQuantidade(
                estoque.getQuantidade() - movimentacao.getQuantidade()
            );
        }

        // 5. Definir a data da movimentação
        movimentacao.setDataMovimentacao(LocalDateTime.now());

        // 6. Associar a entidade de estoque encontrada
        movimentacao.setEstoque(estoque);

        // 7. Salvar o novo saldo e o histórico
        estoqueRepository.save(estoque);

        return movimentacaoRepository.save(movimentacao);
    }
}
