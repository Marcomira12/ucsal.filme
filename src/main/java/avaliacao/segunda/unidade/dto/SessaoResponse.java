package avaliacao.segunda.unidade.dto;

import avaliacao.segunda.unidade.model.Sessao;

import java.time.LocalDateTime;

public record SessaoResponse(Integer id, LocalDateTime dataHora, String sala, Integer filmeId) {

    public static SessaoResponse from(Sessao sessao) {
        return new SessaoResponse(sessao.getId(), sessao.getDataHora(), sessao.getSala(), sessao.getFilme().getId());
    }
}
