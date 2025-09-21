package br.com.api.digitaldriver.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import br.com.api.digitaldriver.domain.Modelo;

public interface ModeloRepository extends JpaRepository<Modelo, Long> {
}