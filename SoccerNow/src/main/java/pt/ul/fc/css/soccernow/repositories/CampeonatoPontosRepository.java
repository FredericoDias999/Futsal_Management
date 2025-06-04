package pt.ul.fc.css.soccernow.repositories;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import pt.ul.fc.css.soccernow.entities.CampeonatoPontos;

public interface CampeonatoPontosRepository extends JpaRepository<CampeonatoPontos, Long> {

    List<CampeonatoPontos> findByNomeContainingIgnoreCase(String nome);

    @Query("SELECT c FROM CampeonatoPontos c JOIN c.equipas e WHERE e.id = :equipaId")
    List<CampeonatoPontos> findByEquipaId(@Param("equipaId") Long equipaId);

    @Query("""
    SELECT c FROM CampeonatoPontos c
    WHERE
      (:minRealizados IS NULL OR
        (SELECT COUNT(j) FROM Jogo j WHERE j MEMBER OF c.jogos AND j.date < CURRENT_TIMESTAMP) >= :minRealizados)
      AND
      (:minPorRealizar IS NULL OR
        (SELECT COUNT(j) FROM Jogo j WHERE j MEMBER OF c.jogos AND j.date > CURRENT_TIMESTAMP) >= :minPorRealizar)
    """)
    List<CampeonatoPontos> findByNumJogosRealizadosAndPorRealizar(
        @Param("minRealizados") Integer minRealizados,
        @Param("minPorRealizar") Integer minPorRealizar
    );
}
