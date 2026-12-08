package com.apkfinancas.financas_api.dto;

import com.apkfinancas.financas_api.model.Entrada;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EntradaResponse(
        Long id,
        String descricao,
        BigDecimal valor,
        LocalDate data,
        Long categoriaId,
        String categoriaNome) {

    public static EntradaResponse from(Entrada e) {
        var cat = e.getCategoria();
        return new EntradaResponse(e.getId(), e.getDescricao(), e.getValor(), e.getData(),
                cat == null ? null : cat.getId(),
                cat == null ? null : cat.getNome());
    }
}
