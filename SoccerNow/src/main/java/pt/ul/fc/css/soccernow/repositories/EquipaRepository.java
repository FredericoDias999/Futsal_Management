package pt.ul.fc.css.soccernow.repositories;


import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import pt.ul.fc.css.soccernow.entities.Equipa;

@Repository
public interface EquipaRepository extends JpaRepository<Equipa, Long> {

    public Equipa findByNome(String nome);
}
