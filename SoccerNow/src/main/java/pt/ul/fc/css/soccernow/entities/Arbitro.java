package pt.ul.fc.css.soccernow.entities;

import jakarta.persistence.*;

@Entity
public class Arbitro extends Utilizador {

  boolean certificado;

  public Arbitro(String nome, boolean certificado) {
    super(nome);
    this.certificado = certificado;
  }

  public Arbitro() {}

  public boolean isCertificado() {
    return certificado;
  }

  public void setCertificado(boolean certificado) {
    this.certificado = certificado;
  }
}
