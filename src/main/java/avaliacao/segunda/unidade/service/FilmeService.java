package avaliacao.segunda.unidade.service;

import avaliacao.segunda.unidade.dto.FilmeRequest;
import avaliacao.segunda.unidade.dto.FilmeResponse;
import avaliacao.segunda.unidade.dto.SessaoResponse;
import avaliacao.segunda.unidade.exception.RecursoNaoEncontradoException;
import avaliacao.segunda.unidade.model.Filme;
import avaliacao.segunda.unidade.repository.FilmeRepository;
import avaliacao.segunda.unidade.repository.SessaoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FilmeService {

    private final FilmeRepository filmeRepository;
    private final SessaoRepository sessaoRepository;

    public List<FilmeResponse> listar() {
        return filmeRepository.findAll().stream().map(FilmeResponse::from).toList();
    }

    public FilmeResponse buscarPorId(Integer id) {
        return FilmeResponse.from(buscarEntidade(id));
    }

    public List<SessaoResponse> listarSessoes(Integer filmeId) {
        buscarEntidade(filmeId);
        return sessaoRepository.findByFilmeId(filmeId).stream().map(SessaoResponse::from).toList();
    }

    @Transactional
    public FilmeResponse criar(FilmeRequest request) {
        Filme filme = new Filme();
        filme.setTitulo(request.titulo());
        filme.setDuracao(request.duracao());
        return FilmeResponse.from(filmeRepository.save(filme));
    }

    @Transactional
    public FilmeResponse atualizar(Integer id, FilmeRequest request) {
        Filme filme = buscarEntidade(id);
        filme.setTitulo(request.titulo());
        filme.setDuracao(request.duracao());
        return FilmeResponse.from(filmeRepository.save(filme));
    }

    @Transactional
    public void deletar(Integer id) {
        filmeRepository.delete(buscarEntidade(id));
    }

    public Filme buscarEntidade(Integer id) {
        return filmeRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Filme não encontrado: " + id));
    }
}
