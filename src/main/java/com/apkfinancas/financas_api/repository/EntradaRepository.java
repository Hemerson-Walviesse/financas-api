package com.apkfinancas.financas_api.repository;

import com.apkfinancas.financas_api.model.Entrada;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EntradaRepository extends JpaRepository<Entrada, Long> {
    List<Entrada> findByUsuarioIdAndDataBetweenOrderByData(Long usuarioId, LocalDate de, LocalDate ate);
    Optional<Entrada> findByIdAndUsuarioId(Long id, Long usuarioId);

    /** Soma dos valores com data depois de "depois" (exclusivo) e até "ate" (inclusivo). */
    @Query("select coalesce(sum(e.valor), 0) from Entrada e where e.usuario.id = :usuarioId and e.data > :depois and e.data <= :ate")
    BigDecimal somaPeriodo(@Param("usuarioId") Long usuarioId, @Param("depois") LocalDate depois, @Param("ate") LocalDate ate);
    Optional<Entrada> findFirstByUsuarioIdAndChaveExterna(Long usuarioId, String chaveExterna);
    boolean existsByCategoriaId(Long categoriaId);
}
