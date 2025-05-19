package pt.ul.fc.css.soccernow.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pt.ul.fc.css.soccernow.entities.Golo;
import pt.ul.fc.css.soccernow.entities.Jogador;

public interface GoloRepository extends JpaRepository<Golo, Long> {
  void deleteAllByJogador(Jogador jogador);
}
