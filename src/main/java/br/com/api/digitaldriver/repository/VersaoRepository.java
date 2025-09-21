package br.com.api.digitaldriver.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.api.digitaldriver.domain.Versao;

public interface VersaoRepository extends JpaRepository<Versao, Long> {
}