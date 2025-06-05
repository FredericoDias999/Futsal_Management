package pt.ul.fc.css.soccernow.repositories;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pt.ul.fc.css.soccernow.entities.Equipa;

@Repository
public interface EquipaRepository extends JpaRepository<Equipa, Long> {

  public Equipa findByNome(String nome);

  List<Equipa> findByNomeContainingIgnoreCase(String nome);

  @Query("SELECT e FROM Equipa e WHERE SIZE(e.jogadores) = :numJogadores")
  List<Equipa> findByNumeroJogadores(@Param("numJogadores") int numJogadores);

  @Query("SELECT e FROM Equipa e WHERE SIZE(e.conquistas) = :numConquistas")
  List<Equipa> findByNumeroConquistas(@Param("numConquistas") int numConquistas);
  @Query("""
    SELECT e FROM Equipa e
    WHERE (
      SELECT COUNT(est)
      FROM Estatisticas est
      WHERE 
        (est.resultado = 'VITORIA_CASA' AND est.jogo.titularCasa.equipa = e)
        OR
        (est.resultado = 'VITORIA_FORA' AND est.jogo.titularFora.equipa = e)
    ) = :numVitorias
    """)
  List<Equipa> findByNumeroVitorias(@Param("numVitorias") long numVitorias);

  @Query("""
    SELECT e FROM Equipa e
    WHERE (
      SELECT COUNT(est)
      FROM Estatisticas est
      WHERE est.resultado = 'EMPATE'
        AND (est.jogo.titularCasa.equipa = e OR est.jogo.titularFora.equipa = e)
    ) = :numEmpates
    """)
  List<Equipa> findByNumeroEmpates(@Param("numEmpates") long numEmpates);

  @Query("""
  SELECT e FROM Equipa e
  WHERE (
    SELECT COUNT(est)
    FROM Estatisticas est
    WHERE
      (est.resultado = 'VITORIA_CASA' AND est.jogo.titularFora.equipa = e)
      OR
      (est.resultado = 'VITORIA_FORA' AND est.jogo.titularCasa.equipa = e)
  ) = :numDerrotas
  """)
  List<Equipa> findByNumeroDerrotas(@Param("numDerrotas") long numDerrotas);

  @Query("""
    SELECT e FROM Equipa e
    WHERE NOT EXISTS (
      SELECT j FROM Jogador j
      WHERE j MEMBER OF e.jogadores AND j.isGk = true
    )
  """)
  List<Equipa> findTeamsMissingGoalkeeper();

  @Query("""
  SELECT e FROM Equipa e
  WHERE EXISTS (
    SELECT j FROM Jogador j
    WHERE j MEMBER OF e.jogadores AND j.isGk = true
  )
  """)
  List<Equipa> findTeamsWithGoalkeeper();
}
