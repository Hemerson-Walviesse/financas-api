package com.apkfinancas.financas_api.repository;

import com.apkfinancas.financas_api.model.Entrada;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EntradaRepository extends JpaRepository<Entrada, Long> {
    List<Entrada> findByUsuarioIdAndDataBetweenOrderByData(Long usuarioId, LocalDate de, LocalDate ate);
    Optional<Entrada> findByIdAndUsuarioId(Long id, Long usuarioId);
    Optional<Entrada> findFirstByUsuarioIdAndChaveExterna(Long usuarioId, String chaveExterna);
    boolean existsByCategoriaId(Long categoriaId);
}
