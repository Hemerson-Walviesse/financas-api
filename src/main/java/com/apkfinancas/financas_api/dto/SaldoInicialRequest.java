package com.apkfinancas.financas_api.dto;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Saldo real da conta (pode ser negativo) no dia informado, já com os lançamentos desse dia até agora. */
public record SaldoInicialRequest(@NotNull BigDecimal valor, @NotNull LocalDate data) {}
