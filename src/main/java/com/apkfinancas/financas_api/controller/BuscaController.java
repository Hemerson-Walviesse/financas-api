package com.apkfinancas.financas_api.controller;

import com.apkfinancas.financas_api.dto.TransacaoResponse;
import com.apkfinancas.financas_api.security.UsuarioLogado;
import com.apkfinancas.financas_api.service.BuscaService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/transacoes")
@RequiredArgsConstructor
public class BuscaController {

    private final BuscaService service;

    /** ?texto=uber&tipo=GASTO&categoria=Transporte&de=2026-11-01&ate=2026-12-31 (todos opcionais) */
    @GetMapping
    public List<TransacaoResponse> buscar(@UsuarioLogado Long usuarioId,
                                          @RequestParam(required = false) String texto,
                                          @RequestParam(required = false) String tipo,
                                          @RequestParam(required = false) String categoria,
                                          @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate de,
                                          @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate ate) {
        return service.buscar(usuarioId, texto, tipo, categoria, de, ate);
    }
}
