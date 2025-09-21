package br.com.api.digitaldriver.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.api.digitaldriver.domain.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}