package ucsal.filme.controller;

import lombok.RequiredArgsConstructor;
import ucsal.filme.dto.FilmeRequest;
import ucsal.filme.dto.FilmeResponse;
import ucsal.filme.dto.SessaoResponse;
import ucsal.filme.service.FilmeService;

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
