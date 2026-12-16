package com.apkfinancas.financas_api.repository;

import com.apkfinancas.financas_api.model.Gasto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface GastoRepository extends JpaRepository<Gasto, Long> {
    List<Gasto> findByUsuarioIdAndDataBetweenOrderByData(Long usuarioId, LocalDate de, LocalDate ate);
    Optional<Gasto> findByIdAndUsuarioId(Long id, Long usuarioId);

    /** Soma dos valores com data depois de "depois" (exclusivo) e até "ate" (inclusivo). */
    @Query("select coalesce(sum(g.valor), 0) from Gasto g where g.usuario.id = :usuarioId and g.data > :depois and g.data <= :ate")
    BigDecimal somaPeriodo(@Param("usuarioId") Long usuarioId, @Param("depois") LocalDate depois, @Param("ate") LocalDate ate);
    boolean existsByCategoriaId(Long categoriaId);
    Optional<Gasto> findFirstByUsuarioIdAndChaveExterna(Long usuarioId, String chaveExterna);
}
