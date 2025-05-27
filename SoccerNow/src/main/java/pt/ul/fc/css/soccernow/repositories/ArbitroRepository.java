package pt.ul.fc.css.soccernow.repositories;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pt.ul.fc.css.soccernow.entities.Arbitro;

@Repository
public interface ArbitroRepository extends JpaRepository<Arbitro, Long> {
  List<Arbitro> findByNomeContainingIgnoreCase(String nome);

  @Query(
      "SELECT a FROM Arbitro a JOIN Jogo j JOIN j.arbitros arb "
          + "WHERE arb = a GROUP BY a HAVING COUNT(j) = :numJogos")
  List<Arbitro> findByNumeroJogosOficiados(@Param("numJogos") long numJogos);

  @Query(
      "SELECT a FROM Arbitro a JOIN Cartao c JOIN c.arbitro arb"
          + " WHERE arb = a GROUP BY a HAVING COUNT(c) = :numCartoes")
  List<Arbitro> findByNumeroCartoesMostrados(@Param("numCartoes") long numCartoes);
}
