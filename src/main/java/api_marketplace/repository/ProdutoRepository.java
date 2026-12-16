package api_marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import api_marketplace.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    
    boolean existsByNomeAndTamanhoAndCor(
    String nome,
    String tamanho,
    String cor
);

    
}