package api_marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import api_marketplace.model.Estoque;

public interface EstoqueRepository extends JpaRepository<Estoque, Long> {

}