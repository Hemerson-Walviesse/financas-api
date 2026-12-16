package com.apkfinancas.financas_api.controller;

import com.apkfinancas.financas_api.dto.SaldoInicialRequest;
import com.apkfinancas.financas_api.dto.SaldoInicialResponse;
import com.apkfinancas.financas_api.security.UsuarioLogado;
import com.apkfinancas.financas_api.service.SaldoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/saldo-inicial")
@RequiredArgsConstructor
public class SaldoController {

    private final SaldoService service;

    @GetMapping
    public SaldoInicialResponse buscar(@UsuarioLogado Long usuarioId) {
        return service.buscar(usuarioId);
    }

    /** {"valor": -300.00, "data": "2026-10-16"} = saldo real da conta no fim desse dia */
    @PutMapping
    public SaldoInicialResponse definir(@UsuarioLogado Long usuarioId, @Valid @RequestBody SaldoInicialRequest req) {
        return service.definir(usuarioId, req);
    }
}
