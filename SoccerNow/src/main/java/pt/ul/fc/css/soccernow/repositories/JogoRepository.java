package pt.ul.fc.css.soccernow.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import pt.ul.fc.css.soccernow.entities.Jogo;
import pt.ul.fc.css.soccernow.entities.Titular;

public interface JogoRepository extends JpaRepository<Jogo, Long> {
  boolean existsByTitularCasaOrTitularFora(Titular titularCasa, Titular titularFora);

  @Query("SELECT j FROM Jogo j WHERE j.date < CURRENT_TIMESTAMP")
  List<Jogo> findJogosRealizados();

  @Query("SELECT j FROM Jogo j WHERE j.date >= CURRENT_TIMESTAMP")
  List<Jogo> findJogosFuturos();

  @Query("""
  SELECT j FROM Jogo j
  WHERE j.estatisticas IS NOT NULL
    AND (j.estatisticas.golosCasa + j.estatisticas.golosFora) >= :minGolos
  """)
  List<Jogo> findByTotalMinimoGolos(@Param("minGolos") int minGolos);

  @Query("""
  SELECT j FROM Jogo j
  WHERE j.estatisticas IS NOT NULL
    AND (j.estatisticas.golosCasa + j.estatisticas.golosFora) BETWEEN :min AND :max
  """)
  List<Jogo> findByTotalGolosBetween(@Param("min") int min, @Param("max") int max);

  @Query("SELECT j FROM Jogo j WHERE LOWER(j.campo) LIKE LOWER(CONCAT('%', :local, '%'))")
  List<Jogo> findByLocalizacaoContainingIgnoreCase(@Param("local") String local);

  @Query(value = """
  SELECT * FROM jogo j
  WHERE EXTRACT(HOUR FROM j.date) BETWEEN :startHour AND :endHour
  """, nativeQuery = true)
  List<Jogo> findByTurno(@Param("startHour") int startHour, @Param("endHour") int endHour);
}
