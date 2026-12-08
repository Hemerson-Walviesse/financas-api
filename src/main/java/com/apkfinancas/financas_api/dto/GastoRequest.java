package com.apkfinancas.financas_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * categoriaId OU categoriaNome (o nome cria a categoria se ela não existir).
 * chaveExterna: opcional; se já existir um gasto com ela, a API devolve o existente em vez de duplicar.
 */
public record GastoRequest(
        @NotBlank String descricao,
        @NotNull @Positive BigDecimal valor,
        @NotNull LocalDate data,
        Long categoriaId,
        @Size(max = 60) String categoriaNome,
        @Size(max = 100) String chaveExterna) {}
