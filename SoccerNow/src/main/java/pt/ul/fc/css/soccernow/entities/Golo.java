package pt.ul.fc.css.soccernow.entities;

import jakarta.persistence.*;

@Entity
public class Golo {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private int minuteScored;

  @ManyToOne
  @JoinColumn(name = "jogador_id")
  private Jogador jogador;

  @ManyToOne
  @JoinColumn(name = "estatisticas_id")
  private Estatisticas estatisticas;

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public int getMinuteScored() {
    return minuteScored;
  }

  public void setMinuteScored(int minuteScored) {
    this.minuteScored = minuteScored;
  }

  public Jogador getJogador() {
    return jogador;
  }

  public void setJogador(Jogador jogador) {
    this.jogador = jogador;
  }

  public Estatisticas getEstatisticas() {
    return estatisticas;
  }

  public void setEstatisticas(Estatisticas estatisticas) {
    this.estatisticas = estatisticas;
  }
}
