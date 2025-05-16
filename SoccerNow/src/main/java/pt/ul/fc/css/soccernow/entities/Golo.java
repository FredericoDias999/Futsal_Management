package pt.ul.fc.css.soccernow.entities;

import jakarta.persistence.*;

@Entity
public class Golo {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long pkId;

  private int minuteScored;

  @ManyToOne
  @JoinColumn(name = "jogador_id")
  private Jogador jogador;

  @ManyToOne
  @JoinColumn(name = "estatisticas_id")
  private Estatisticas estatisticas;

  public Long getPkId() {
    return pkId;
  }

  public void setPkId(Long pkId) {
    this.pkId = pkId;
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
