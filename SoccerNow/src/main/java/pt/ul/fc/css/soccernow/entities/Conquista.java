package pt.ul.fc.css.soccernow.entities;

import jakarta.persistence.*;

@Entity
public class Conquista {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Enumerated(EnumType.STRING)
  private PosicaoPodio posicao;

  @ManyToOne
  @JoinColumn(name = "campeonato_id", nullable = false)
  private Campeonato campeonato;

  @ManyToOne(optional = false)
  @JoinColumn(name = "equipa_id", nullable = false)
  private Equipa equipa;

  // Construtores
  public Conquista() {}

  public Conquista(PosicaoPodio posicao, Campeonato campeonato) {
    this.posicao = posicao;
    this.campeonato = campeonato;
  }

  // Getters e Setters
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public PosicaoPodio getPosicao() {
    return posicao;
  }

  public void setPosicao(PosicaoPodio posicao) {
    this.posicao = posicao;
  }

  public Campeonato getCampeonato() {
    return campeonato;
  }

  public void setCampeonato(Campeonato campeonato) {
    this.campeonato = campeonato;
  }

  public Equipa getEquipa() {
    return equipa;
  }

  public void setEquipa(Equipa equipa) {
    this.equipa = equipa;
  }

  public enum PosicaoPodio {
    PRIMEIRO,
    SEGUNDO,
    TERCEIRO
  }
}
