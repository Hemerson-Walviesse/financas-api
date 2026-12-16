package com.apkfinancas.financas_api.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Gasto ou entrada numa lista só, para a busca. tipo = "GASTO" ou "ENTRADA". */
public record TransacaoResponse(
        String tipo,
        Long id,
        String descricao,
        BigDecimal valor,
        LocalDate data,
        String categoriaNome) {

    public static TransacaoResponse de(GastoResponse g) {
        return new TransacaoResponse("GASTO", g.id(), g.descricao(), g.valor(), g.data(), g.categoriaNome());
    }

    public static TransacaoResponse de(EntradaResponse e) {
        return new TransacaoResponse("ENTRADA", e.id(), e.descricao(), e.valor(), e.data(), e.categoriaNome());
    }
}
