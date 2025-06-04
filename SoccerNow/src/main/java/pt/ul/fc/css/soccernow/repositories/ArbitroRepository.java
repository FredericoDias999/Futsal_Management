package pt.ul.fc.css.soccernow.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import pt.ul.fc.css.soccernow.entities.Arbitro;

@Repository
public interface ArbitroRepository extends JpaRepository<Arbitro, Long> {

    // Filtro por nome
    List<Arbitro> findByNomeContainingIgnoreCase(String nome);

    // Filtro por certificado
    List<Arbitro> findByCertificado(boolean certificado);

    @Query("""
    SELECT a FROM Arbitro a
    WHERE (
        SELECT COUNT(j)
        FROM Jogo j
        WHERE j.arbitroPrincipal = a
    ) = :numJogos
    """)
    List<Arbitro> findByNumJogosArbitrados(@Param("numJogos") long numJogos);

    @Query("""
    SELECT a FROM Arbitro a
    WHERE (
    SELECT COUNT(c)
    FROM Cartao c
    WHERE c.estatisticas.jogo.arbitroPrincipal = a
    ) = :numCartoes
    """)
    List<Arbitro> findByNumCartoes(@Param("numCartoes") long numCartoes);
}

