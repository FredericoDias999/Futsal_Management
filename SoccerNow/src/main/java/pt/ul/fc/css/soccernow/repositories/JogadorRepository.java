package pt.ul.fc.css.soccernow.repositories;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pt.ul.fc.css.soccernow.entities.Jogador;

@Repository
public interface JogadorRepository extends JpaRepository<Jogador, Long> {

  // Filtro por nome
  List<Jogador> findByNomeContainingIgnoreCase(String nome);

  // Filtro por posição (GK ou não)
  List<Jogador> findByIsGk(boolean isGk);

  // Filtro por número de golos
  @Query(
      """
      SELECT j FROM Jogador j
      WHERE (SELECT COUNT(g) FROM Golo g WHERE g.jogador = j) = :numGolos
      """)
  List<Jogador> findByNumGolos(@Param("numGolos") long numGolos);

  // Filtro por número de cartões
  @Query(
      """
      SELECT j FROM Jogador j
      WHERE (SELECT COUNT(c) FROM Cartao c WHERE c.jogador = j) = :numCartoes
      """)
  List<Jogador> findByNumCartoes(@Param("numCartoes") long numCartoes);

  // Filtro por número de jogos realizados
  @Query(
      """
      SELECT j FROM Jogador j
      WHERE (
        SELECT COUNT(DISTINCT e.jogo)
        FROM Estatisticas e
        JOIN e.golos g
        WHERE g.jogador = j
      ) = :numJogos
      """)
  List<Jogador> findByNumJogosRealizados(@Param("numJogos") long numJogos);
}
