package api_marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import api_marketplace.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

}