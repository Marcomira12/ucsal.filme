package avaliacao.segunda.unidade.dto;

import java.time.LocalDateTime;

public record SessaoRequest(LocalDateTime dataHora, String sala, Integer filmeId) {
}
