package pt.ul.fc.css.soccernow.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import pt.ul.fc.css.soccernow.entities.Jogo;
import pt.ul.fc.css.soccernow.entities.Titular;

public interface JogoRepository extends JpaRepository<Jogo, Long> {
  boolean existsByTitularCasaOrTitularFora(Titular titularCasa, Titular titularFora);
}
