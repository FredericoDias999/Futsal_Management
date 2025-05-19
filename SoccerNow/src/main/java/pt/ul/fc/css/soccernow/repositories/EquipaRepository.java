package pt.ul.fc.css.soccernow.repositories;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pt.ul.fc.css.soccernow.entities.Equipa;
import pt.ul.fc.css.soccernow.entities.Jogador;

@Repository
public interface EquipaRepository extends JpaRepository<Equipa, Long> {

  public Equipa findByNome(String nome);

  List<Equipa> findAllByJogadoresContaining(Jogador jogador);
}
