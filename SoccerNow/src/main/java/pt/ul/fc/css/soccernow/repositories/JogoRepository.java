package pt.ul.fc.css.soccernow.repositories;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import pt.ul.fc.css.soccernow.entities.Campo;
import pt.ul.fc.css.soccernow.entities.Jogo;
import pt.ul.fc.css.soccernow.entities.Titular;
import pt.ul.fc.css.soccernow.entities.Turno;

public interface JogoRepository extends JpaRepository<Jogo, Long> {
  boolean existsByTitularCasaOrTitularFora(Titular titularCasa, Titular titularFora);

  boolean existsByDateAndCampoAndTurno(LocalDateTime date, Campo campo, Turno turno);

  // Jogos realizados
  List<Jogo> findByConcluidoTrue();

  // Jogos a realizar
  List<Jogo> findByConcluidoFalse();

  // Filtro por localização (campo)
  List<Jogo> findByCampo(Campo campo);

  // Filtro por turno (manhã, tarde ou noite)
  List<Jogo> findByTurno(Turno turno);

  // Filtro por quantidade total de golos no jogo (golosCasa + golosFora)
  @Query(
      """
        SELECT j FROM Jogo j
        JOIN Estatisticas e ON e.jogo = j
        WHERE (e.golosCasa + e.golosFora) = :numGolos
      """)
  List<Jogo> findByTotalGolos(@Param("numGolos") int numGolos);
}
