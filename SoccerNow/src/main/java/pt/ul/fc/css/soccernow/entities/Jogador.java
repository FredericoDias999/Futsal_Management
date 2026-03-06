package pt.ul.fc.css.soccernow.entities;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("JOGADOR")
public class Jogador extends Utilizador {

  private boolean isGk;

  public Jogador(String nome, boolean isGk) {
    super(nome);
    this.isGk = isGk;
  }

  public Jogador() {}

  public boolean getPosition() {
    return isGk;
  }

  public void setPosition(boolean isGk) {
    this.isGk = isGk;
  }
}
