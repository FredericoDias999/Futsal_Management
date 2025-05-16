package pt.ul.fc.css.soccernow.repositories;

import org.springframework.stereotype.Repository;

import pt.ul.fc.css.soccernow.entities.Jogador;

import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface JogadorRepository extends JpaRepository<Jogador, Long> {

}
