package api_marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import api_marketplace.model.MovimentacaoEstoque;

public interface MovimentacaoEstoqueRepository extends JpaRepository<MovimentacaoEstoque, Long> {

}