package ucsal.filme.dto;

import java.time.LocalDateTime;

import ucsal.filme.model.Sessao;

public record SessaoResponse(Integer id, LocalDateTime dataHora, String sala, Integer filmeId) {

    public static SessaoResponse from(Sessao sessao) {
        return new SessaoResponse(sessao.getId(), sessao.getDataHora(), sessao.getSala(), sessao.getFilme().getId());
    }
}
