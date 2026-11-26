package avaliacao.segunda.unidade.controller;

import avaliacao.segunda.unidade.dto.FilmeRequest;
import avaliacao.segunda.unidade.dto.FilmeResponse;
import avaliacao.segunda.unidade.dto.SessaoResponse;
import avaliacao.segunda.unidade.service.FilmeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/filmes")
@RequiredArgsConstructor
public class FilmeController {

    private final FilmeService filmeService;

    @GetMapping
    public List<FilmeResponse> listar() {
        return filmeService.listar();
    }

    @GetMapping("/{id}")
    public FilmeResponse buscarPorId(@PathVariable Integer id) {
        return filmeService.buscarPorId(id);
    }

    @GetMapping("/{id}/sessoes")
    public List<SessaoResponse> listarSessoes(@PathVariable Integer id) {
        return filmeService.listarSessoes(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FilmeResponse criar(@RequestBody FilmeRequest request) {
        return filmeService.criar(request);
    }

    @PutMapping("/{id}")
    public FilmeResponse atualizar(@PathVariable Integer id, @RequestBody FilmeRequest request) {
        return filmeService.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Integer id) {
        filmeService.deletar(id);
    }
}
