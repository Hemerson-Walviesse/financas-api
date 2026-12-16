package com.apkfinancas.financas_api.service;

import com.apkfinancas.financas_api.dto.EntradaResponse;
import com.apkfinancas.financas_api.dto.GastoResponse;
import com.apkfinancas.financas_api.dto.TransacaoResponse;
import com.apkfinancas.financas_api.repository.EntradaRepository;
import com.apkfinancas.financas_api.repository.GastoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.Normalizer;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/** Busca em gastos e entradas de qualquer mês, por texto, tipo, categoria e período. */
@Service
@RequiredArgsConstructor
public class BuscaService {

    private static final LocalDate INICIO = LocalDate.of(1900, 1, 1);
    private static final LocalDate FIM = LocalDate.of(2999, 12, 31);
    /** Teto para a resposta não ficar enorme. */
    private static final int MAXIMO = 1000;

    private final GastoRepository gastos;
    private final EntradaRepository entradas;

    /**
     * @param texto     parte da descrição, sem ligar para acentos ou maiúsculas (opcional)
     * @param tipo      "GASTO", "ENTRADA" ou null para os dois
     * @param categoria nome exato da categoria, "Sem categoria" ou null para todas
     * @param de        primeiro dia (opcional)
     * @param ate       último dia (opcional)
     */
    @Transactional(readOnly = true)
    public List<TransacaoResponse> buscar(Long usuarioId, String texto, String tipo, String categoria,
                                          LocalDate de, LocalDate ate) {
        LocalDate inicio = de != null ? de : INICIO;
        LocalDate fim = ate != null ? ate : FIM;
        String procura = texto == null || texto.isBlank() ? null : simples(texto.trim());

        List<TransacaoResponse> todas = new ArrayList<>();
        if (tipo == null || tipo.equalsIgnoreCase("GASTO")) {
            gastos.findByUsuarioIdAndDataBetweenOrderByData(usuarioId, inicio, fim).stream()
                    .map(GastoResponse::from).map(TransacaoResponse::de).forEach(todas::add);
        }
        if (tipo == null || tipo.equalsIgnoreCase("ENTRADA")) {
            entradas.findByUsuarioIdAndDataBetweenOrderByData(usuarioId, inicio, fim).stream()
                    .map(EntradaResponse::from).map(TransacaoResponse::de).forEach(todas::add);
        }
        return todas.stream()
                .filter(t -> procura == null || simples(t.descricao()).contains(procura)
                        || (t.categoriaNome() != null && simples(t.categoriaNome()).contains(procura)))
                .filter(t -> categoria == null || categoria.isBlank()
                        || (categoria.equals("Sem categoria") ? t.categoriaNome() == null : categoria.equals(t.categoriaNome())))
                .sorted(Comparator.comparing(TransacaoResponse::data).reversed()
                        .thenComparing(TransacaoResponse::id, Comparator.reverseOrder()))
                .limit(MAXIMO)
                .toList();
    }

    private static String simples(String s) {
        return Normalizer.normalize(s, Normalizer.Form.NFD).replaceAll("\\p{M}", "").toLowerCase(Locale.ROOT);
    }
}
