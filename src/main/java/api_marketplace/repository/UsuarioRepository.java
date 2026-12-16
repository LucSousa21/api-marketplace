package api_marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import api_marketplace.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    boolean existsByEmail(String email);
    boolean existsByTelefone(String telefone);

}