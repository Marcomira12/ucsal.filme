package ucsal.filme.dto;

import ucsal.filme.model.Filme;

public record FilmeResponse(Integer id, String titulo, Integer duracao) {

    public static FilmeResponse from(Filme filme) {
        return new FilmeResponse(filme.getId(), filme.getTitulo(), filme.getDuracao());
    }
}
