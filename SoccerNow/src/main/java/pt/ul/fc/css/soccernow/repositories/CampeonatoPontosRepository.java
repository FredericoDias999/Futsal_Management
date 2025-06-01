package pt.ul.fc.css.soccernow.repositories;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pt.ul.fc.css.soccernow.entities.CampeonatoPontos;

public interface CampeonatoPontosRepository extends JpaRepository<CampeonatoPontos, Long> {
  // 1. Filtro por nome
  List<CampeonatoPontos> findByNomeContainingIgnoreCase(String nome);

  // 2. Filtro por equipa (nome de equipa participando em algum jogo)
  @Query(
      """
SELECT DISTINCT c FROM CampeonatoPontos c
JOIN c.equipas e
WHERE e.nome = :nomeEquipa
""")
  List<CampeonatoPontos> findByEquipa(@Param("nomeEquipa") String nomeEquipa);

  // 3. Filtro por número de jogos realizados (concluidos)
  @Query(
      """
SELECT c FROM CampeonatoPontos c
JOIN c.jogos j
WHERE j.concluido = true
GROUP BY c
HAVING COUNT(j) = :numRealizados
""")
  List<CampeonatoPontos> findByNumJogosRealizados(@Param("numRealizados") long numRealizados);

  // 4. Filtro por número de jogos a realizar (não concluidos)
  @Query(
      """
SELECT c FROM CampeonatoPontos c
WHERE (SELECT COUNT(j) FROM Jogo j WHERE j MEMBER OF c.jogos AND j.concluido = false) = :numPorRealizar
""")
  List<CampeonatoPontos> findByNumJogosPorRealizar(@Param("numPorRealizar") long numPorRealizar);
}
