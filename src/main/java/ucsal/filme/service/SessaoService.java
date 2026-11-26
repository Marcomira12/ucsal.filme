package ucsal.filme.service;

import lombok.RequiredArgsConstructor;
import ucsal.filme.dto.SessaoRequest;
import ucsal.filme.dto.SessaoResponse;
import ucsal.filme.exception.RecursoNaoEncontradoException;
import ucsal.filme.model.Sessao;
import ucsal.filme.repository.SessaoRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SessaoService {

    private final SessaoRepository sessaoRepository;
    private final FilmeService filmeService;

    public List<SessaoResponse> listar() {
        return sessaoRepository.findAll().stream().map(SessaoResponse::from).toList();
    }

    public SessaoResponse buscarPorId(Integer id) {
        return SessaoResponse.from(buscarEntidade(id));
    }

    @Transactional
    public SessaoResponse criar(SessaoRequest request) {
        Sessao sessao = new Sessao();
        preencher(sessao, request);
        return SessaoResponse.from(sessaoRepository.save(sessao));
    }

    @Transactional
    public SessaoResponse atualizar(Integer id, SessaoRequest request) {
        Sessao sessao = buscarEntidade(id);
        preencher(sessao, request);
        return SessaoResponse.from(sessaoRepository.save(sessao));
    }

    @Transactional
    public void deletar(Integer id) {
        sessaoRepository.delete(buscarEntidade(id));
    }

    private void preencher(Sessao sessao, SessaoRequest request) {
        sessao.setDataHora(request.dataHora());
        sessao.setSala(request.sala());
        sessao.setFilme(filmeService.buscarEntidade(request.filmeId()));
    }

    private Sessao buscarEntidade(Integer id) {
        return sessaoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Sessão não encontrada: " + id));
    }
}
