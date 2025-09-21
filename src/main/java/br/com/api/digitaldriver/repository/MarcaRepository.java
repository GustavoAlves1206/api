package br.com.api.digitaldriver.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.api.digitaldriver.domain.Marca;

public interface MarcaRepository extends JpaRepository<Marca, Long> {
}
