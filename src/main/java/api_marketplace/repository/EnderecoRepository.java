package api_marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import api_marketplace.model.Endereco;

public interface EnderecoRepository extends JpaRepository<Endereco, Long> {
    boolean existsByUsuarioId(Long usuarioId);
    boolean existsByIdAndUsuarioId(Long id, Long usuarioId);

}