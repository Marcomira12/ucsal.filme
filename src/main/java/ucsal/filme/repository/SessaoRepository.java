package ucsal.filme.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ucsal.filme.model.Sessao;

import java.util.List;

public interface SessaoRepository extends JpaRepository<Sessao, Integer> {

    List<Sessao> findByFilmeId(Integer filmeId);
}
