package ucsal.filme.controller;

import lombok.RequiredArgsConstructor;
import ucsal.filme.dto.SessaoRequest;
import ucsal.filme.dto.SessaoResponse;
import ucsal.filme.service.SessaoService;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sessoes")
@RequiredArgsConstructor
public class SessaoController {

    private final SessaoService sessaoService;

    @GetMapping
    public List<SessaoResponse> listar() {
        return sessaoService.listar();
    }

    @GetMapping("/{id}")
    public SessaoResponse buscarPorId(@PathVariable Integer id) {
        return sessaoService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SessaoResponse criar(@RequestBody SessaoRequest request) {
        return sessaoService.criar(request);
    }

    @PutMapping("/{id}")
    public SessaoResponse atualizar(@PathVariable Integer id, @RequestBody SessaoRequest request) {
        return sessaoService.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Integer id) {
        sessaoService.deletar(id);
    }
}
