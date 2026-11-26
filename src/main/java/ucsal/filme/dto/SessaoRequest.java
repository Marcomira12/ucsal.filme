package ucsal.filme.dto;

import java.time.LocalDateTime;

public record SessaoRequest(LocalDateTime dataHora, String sala, Integer filmeId) {
}
