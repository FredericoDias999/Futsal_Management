package pt.ul.fc.css.soccernow.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pt.ul.fc.css.soccernow.entities.Cartao;
import pt.ul.fc.css.soccernow.entities.Jogador;

public interface CartaoRepository extends JpaRepository<Cartao, Long> {
  void deleteAllByJogador(Jogador jogador);
}
