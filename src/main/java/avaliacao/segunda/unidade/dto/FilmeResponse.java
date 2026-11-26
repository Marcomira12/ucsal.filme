package avaliacao.segunda.unidade.dto;

import avaliacao.segunda.unidade.model.Filme;

public record FilmeResponse(Integer id, String titulo, Integer duracao) {

    public static FilmeResponse from(Filme filme) {
        return new FilmeResponse(filme.getId(), filme.getTitulo(), filme.getDuracao());
    }
}
