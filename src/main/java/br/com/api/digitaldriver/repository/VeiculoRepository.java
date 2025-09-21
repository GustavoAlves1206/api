package br.com.api.digitaldriver.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import br.com.api.digitaldriver.domain.Veiculo;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {

    @Transactional
    @Modifying
    @Query("DELETE FROM Veiculo v WHERE v.usuario.id = :usuarioId")
    void deleteByUsuarioId(@Param("usuarioId") Long usuarioId);

}