package pt.ul.fc.css.soccernow.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import pt.ul.fc.css.soccernow.entities.Arbitro;

@Repository
public interface ArbitroRepository extends JpaRepository<Arbitro, Long> {

}

