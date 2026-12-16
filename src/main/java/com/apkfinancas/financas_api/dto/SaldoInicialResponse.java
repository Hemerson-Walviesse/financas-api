package com.apkfinancas.financas_api.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

/** valor e data ficam null enquanto o usuário não informar o saldo de partida. */
public record SaldoInicialResponse(BigDecimal valor, LocalDate data) {}
