package com.apkfinancas.financas_api.service;

import com.apkfinancas.financas_api.dto.EntradaRequest;
import com.apkfinancas.financas_api.dto.EntradaResponse;
import com.apkfinancas.financas_api.exception.RecursoNaoEncontradoException;
import com.apkfinancas.financas_api.model.Entrada;
import com.apkfinancas.financas_api.repository.EntradaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.YearMonth;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EntradaService {

    private final EntradaRepository repo;
    private final CategoriaService categorias;
    private final UsuarioService usuarios;

    @Transactional(readOnly = true)
    public List<EntradaResponse> listar(Long usuarioId, YearMonth mes) {
        return repo.findByUsuarioIdAndDataBetweenOrderByData(
                        usuarioId, mes.atDay(1), mes.atEndOfMonth()).stream()
                .map(EntradaResponse::from)
                .toList();
    }

    @Transactional
    public EntradaResponse criar(Long usuarioId, EntradaRequest req) {
        Optional<Entrada> existente = req.chaveExterna() == null || req.chaveExterna().isBlank()
                ? Optional.empty()
                : repo.findFirstByUsuarioIdAndChaveExterna(usuarioId, req.chaveExterna());
        if (existente.isPresent()) {
            return EntradaResponse.from(existente.get());
        }
        Entrada e = new Entrada();
        e.setUsuario(usuarios.referencia(usuarioId));
        e.setChaveExterna(req.chaveExterna());
        aplicar(usuarioId, e, req);
        return EntradaResponse.from(repo.save(e));
    }

    @Transactional
    public EntradaResponse atualizar(Long usuarioId, Long id, EntradaRequest req) {
        Entrada e = buscar(usuarioId, id);
        aplicar(usuarioId, e, req);
        return EntradaResponse.from(e);
    }

    @Transactional
    public void excluir(Long usuarioId, Long id) {
        repo.delete(buscar(usuarioId, id));
    }

    private Entrada buscar(Long usuarioId, Long id) {
        return repo.findByIdAndUsuarioId(id, usuarioId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Entrada", id));
    }

    private void aplicar(Long usuarioId, Entrada e, EntradaRequest req) {
        e.setDescricao(req.descricao().trim());
        e.setValor(req.valor());
        e.setData(req.data());
        Long categoriaId = req.categoriaId() != null
                ? req.categoriaId()
                : categorias.buscarOuCriarPorNome(usuarioId, req.categoriaNome());
        e.setCategoria(categorias.buscarOpcional(usuarioId, categoriaId));
    }
}
