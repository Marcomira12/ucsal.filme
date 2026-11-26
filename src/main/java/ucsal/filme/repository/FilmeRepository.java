package ucsal.filme.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ucsal.filme.model.Filme;

public interface FilmeRepository extends JpaRepository<Filme, Integer> {
}
