package com.apkfinancas.financas_api.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

public record ResumoMensalResponse(
        YearMonth mes,
        BigDecimal totalEntradas,
        BigDecimal totalGastos,
        /** entradas - gastos do mês (negativo = gastou mais do que entrou) */
        BigDecimal saldo,
        List<TotalPorCategoria> gastosPorCategoria,
        BigDecimal totalContasEmAberto,
        int quantidadeContasEmAberto,
        List<ContaResponse> proximosVencimentos,
        /** saldo da conta no fim do mês anterior (o que sobrou ou faltou) */
        BigDecimal saldoAnterior,
        /** saldoAnterior + saldo do mês: o que deve estar na conta no fim deste mês */
        BigDecimal saldoFinal,
        /** saldo de partida informado pelo usuário (null se ainda não informou) */
        BigDecimal saldoInicial,
        LocalDate dataSaldoInicial) {

    public record TotalPorCategoria(String categoria, BigDecimal total) {}
}
