package api_marketplace.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import api_marketplace.model.Produto;
import api_marketplace.repository.ProdutoRepository;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto cadastrarProduto(Produto produto) {

        if (produtoRepository.existsByNomeAndTamanhoAndCor(
                produto.getNome(),
                produto.getTamanho(),
                produto.getCor())) {

            throw new IllegalArgumentException(
                "Já há um produto cadastrado com esse nome, tamanho e cor"
            );
        }

        if (produto.getValorUnitario() == null ||
                produto.getValorUnitario().compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                "O valor do produto deve ser maior que zero!"
            );
        }

        if (produto.isAtivo() == null) {
            throw new IllegalArgumentException(
                "É obrigatório informar se o produto está ativo ou inativo!"
            );
        }

        return produtoRepository.save(produto);
    }

    public List<Produto> listarProdutos() {
        return produtoRepository.findAll();
    }
}
