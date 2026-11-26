package avaliacao.segunda.unidade.repository;

import avaliacao.segunda.unidade.model.Sessao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SessaoRepository extends JpaRepository<Sessao, Integer> {

    List<Sessao> findByFilmeId(Integer filmeId);
}
