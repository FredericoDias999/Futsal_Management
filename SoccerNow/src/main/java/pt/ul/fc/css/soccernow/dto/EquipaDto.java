package pt.ul.fc.css.soccernow.dto;

import java.util.ArrayList;
import java.util.List;

public class EquipaDto {
  private Long id;
  private String nome;
  private List<JogadorDto> jogadores;
  private TitularDto equipaInicial;

  // private List<JogoDto> historicoJogos;
  // private List<ConquistaDto> conquistas;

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

  /*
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
  }*/

}
