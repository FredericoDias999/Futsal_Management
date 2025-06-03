package pt.ul.fc.css.soccernow.repositories;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import pt.ul.fc.css.soccernow.entities.Jogador;
import pt.ul.fc.css.soccernow.entities.Titular;

public interface TitularRepository extends JpaRepository<Titular, Long> {

  List<Titular> findAllByJogadoresContaining(Jogador jogador);

  Titular findByNome(String titularNome);
}
