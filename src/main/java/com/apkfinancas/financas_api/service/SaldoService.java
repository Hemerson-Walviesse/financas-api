package com.apkfinancas.financas_api.service;

import com.apkfinancas.financas_api.dto.SaldoInicialRequest;
import com.apkfinancas.financas_api.dto.SaldoInicialResponse;
import com.apkfinancas.financas_api.exception.RecursoNaoEncontradoException;
import com.apkfinancas.financas_api.model.Usuario;
import com.apkfinancas.financas_api.repository.EntradaRepository;
import com.apkfinancas.financas_api.repository.GastoRepository;
import com.apkfinancas.financas_api.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

/**
 * Saldo da conta em qualquer dia, a partir do saldo de partida do usuário:
 * saldo(D) = saldoInicial + entradas - gastos entre a data inicial e D.
 * Sem saldo de partida, conta tudo desde o primeiro lançamento, partindo de zero.
 */
@Service
@RequiredArgsConstructor
public class SaldoService {

    /** Data antes de qualquer lançamento, usada quando não há saldo de partida. */
    private static final LocalDate INICIO = LocalDate.of(1900, 1, 1);

    private final UsuarioRepository usuarios;
    private final GastoRepository gastos;
    private final EntradaRepository entradas;

    @Transactional(readOnly = true)
    public SaldoInicialResponse buscar(Long usuarioId) {
        Usuario u = usuario(usuarioId);
        return new SaldoInicialResponse(u.getSaldoInicial(), u.getDataSaldoInicial());
    }

    /**
     * Recebe o saldo do banco no dia informado (normalmente hoje, já com os lançamentos do dia)
     * e guarda como saldo no fim do dia anterior, descontando o que o app tem nesse dia.
     * Assim, o que for lançado mais tarde no mesmo dia também entra na conta.
     */
    @Transactional
    public SaldoInicialResponse definir(Long usuarioId, SaldoInicialRequest req) {
        Usuario u = usuario(usuarioId);
        LocalDate vespera = req.data().minusDays(1);
        BigDecimal doDia = movimento(usuarioId, vespera, req.data());
        u.setSaldoInicial(req.valor().subtract(doDia).setScale(2, RoundingMode.HALF_UP));
        u.setDataSaldoInicial(vespera);
        return new SaldoInicialResponse(u.getSaldoInicial(), u.getDataSaldoInicial());
    }

    /** Saldo no fim do dia {@code dia}. */
    @Transactional(readOnly = true)
    public BigDecimal saldoNoFimDo(Long usuarioId, LocalDate dia) {
        Usuario u = usuario(usuarioId);
        BigDecimal base = u.getSaldoInicial() != null ? u.getSaldoInicial() : BigDecimal.ZERO;
        LocalDate dataBase = u.getDataSaldoInicial() != null ? u.getDataSaldoInicial() : INICIO;
        if (!dia.isBefore(dataBase)) {
            return base.add(movimento(usuarioId, dataBase, dia));
        }
        // dia antes do saldo de partida: desfaz o que aconteceu entre o dia e a data de partida
        return base.subtract(movimento(usuarioId, dia, dataBase));
    }

    /** Entradas menos gastos com data depois de "depois" e até "ate". */
    private BigDecimal movimento(Long usuarioId, LocalDate depois, LocalDate ate) {
        return entradas.somaPeriodo(usuarioId, depois, ate).subtract(gastos.somaPeriodo(usuarioId, depois, ate));
    }

    private Usuario usuario(Long usuarioId) {
        return usuarios.findById(usuarioId).orElseThrow(() -> new RecursoNaoEncontradoException("Usuário", usuarioId));
    }
}
