package pt.ul.fc.di.css.javafxexample.dto;

import java.util.List;

public class TitularDto {
  private Long id;

  private String nome;

  private List<JogadorDto> jogadores;
  private JogadorDto gk;
  private Long equipaId;

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public List<JogadorDto> getJogadores() {
    return jogadores;
  }

  public void setJogadores(List<JogadorDto> jogadores) {
    this.jogadores = jogadores;
  }

  public JogadorDto getGk() {
    return gk;
  }

  public void setGk(JogadorDto gk) {
    this.gk = gk;
  }

  public Long getEquipaId() {
    return equipaId;
  }

  public void setEquipaId(Long equipaId) {
    this.equipaId = equipaId;
  }
}
