package pt.ul.fc.css.soccernow.entities;

import jakarta.persistence.Embeddable;

@Embeddable
public class Pontuacao {
  private Long equipaId;

  private int pontos;

  public Pontuacao() {}

  public Pontuacao(Long equipaId, int pontos) {
    this.equipaId = equipaId;
    this.pontos = pontos;
  }

  public Long getEquipaId() {
    return equipaId;
  }

  public void setEquipaId(Long equipaId) {
    this.equipaId = equipaId;
  }

  public int getPontos() {
    return pontos;
  }

  public void setPontos(int pontos) {
    this.pontos = pontos;
  }
}
