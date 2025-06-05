package pt.ul.fc.di.css.javafxexample.dto;

import java.util.ArrayList;
import java.util.List;

public class EquipaDto {
  private Long id;
  private String nome;
  private List<JogadorDto> jogadores = new ArrayList<>();
  private TitularDto equipaInicial;

  private List<JogoDto> historicoJogos = new ArrayList<>();
  private List<ConquistaDto> conquistas = new ArrayList<>();

  public EquipaDto() {
    this.jogadores = new ArrayList<>();
  }

  public EquipaDto(String nome, List<JogadorDto> jogadores) {
    this.nome = nome;
    this.jogadores = jogadores;
  }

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

  public TitularDto getEquipaInicial() {
    return equipaInicial;
  }

  public void setEquipaInicial(TitularDto equipaInicial) {
    this.equipaInicial = equipaInicial;
  }

  public List<JogoDto> getHistoricoJogos() {
    return historicoJogos;
  }

  public void setHistoricoJogos(List<JogoDto> historicoJogos) {
    this.historicoJogos = historicoJogos;
  }

  public List<ConquistaDto> getConquistas() {
    return conquistas;
  }

  public void setConquistas(List<ConquistaDto> conquistas) {
    this.conquistas = conquistas;
  }

  @Override
  public String toString() {
      return this.nome;  // ou o campo que representa o nome da equipa
  }
}
