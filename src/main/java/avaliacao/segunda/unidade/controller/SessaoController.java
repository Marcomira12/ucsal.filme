package avaliacao.segunda.unidade.controller;

import avaliacao.segunda.unidade.dto.SessaoRequest;
import avaliacao.segunda.unidade.dto.SessaoResponse;
import avaliacao.segunda.unidade.service.SessaoService;
import lombok.RequiredArgsConstructor;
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
