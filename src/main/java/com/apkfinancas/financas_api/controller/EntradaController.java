package com.apkfinancas.financas_api.controller;

import com.apkfinancas.financas_api.dto.EntradaRequest;
import com.apkfinancas.financas_api.dto.EntradaResponse;
import com.apkfinancas.financas_api.security.UsuarioLogado;
import com.apkfinancas.financas_api.service.EntradaService;
import com.apkfinancas.financas_api.util.Datas;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.YearMonth;
import java.util.List;

@RestController
@RequestMapping("/api/entradas")
@RequiredArgsConstructor
public class EntradaController {

    private final EntradaService service;

    /** ?mes=2026-12 (padrão: mês atual) */
    @GetMapping
    public List<EntradaResponse> listar(@UsuarioLogado Long usuarioId,
                                        @RequestParam(required = false) YearMonth mes) {
        return service.listar(usuarioId, mes != null ? mes : Datas.mesAtual());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EntradaResponse criar(@UsuarioLogado Long usuarioId, @Valid @RequestBody EntradaRequest req) {
        return service.criar(usuarioId, req);
    }

    @PutMapping("/{id}")
    public EntradaResponse atualizar(@UsuarioLogado Long usuarioId, @PathVariable Long id,
                                     @Valid @RequestBody EntradaRequest req) {
        return service.atualizar(usuarioId, id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@UsuarioLogado Long usuarioId, @PathVariable Long id) {
        service.excluir(usuarioId, id);
    }
}
