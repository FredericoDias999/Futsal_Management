package pt.ul.fc.css.soccernow.entities;

import jakarta.persistence.*;

@Entity
public class Campeonato {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  /*        private List<Jogo> jogos;

  private List<Equipa> equipas;*/

}
