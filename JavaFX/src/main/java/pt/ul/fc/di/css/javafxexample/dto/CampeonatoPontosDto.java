package pt.ul.fc.di.css.javafxexample.dto;

import java.util.ArrayList;
import java.util.List;

public class CampeonatoPontosDto {

  private Long id;

  private String nome;
  private List<Long> equipasIds = new ArrayList<>();
  private List<Long> jogosIds = new ArrayList<>();
  private List<Long> conquistasIds = new ArrayList<>();
  private List<PontuacaoDto> pontuacoes = new ArrayList<>();

  // Constructors
  public CampeonatoPontosDto() {}

  // Getters and setters
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public List<Long> getEquipasIds() {
    return equipasIds;
  }

  public void setEquipasIds(List<Long> equipasIds) {
    this.equipasIds = equipasIds;
  }

  public List<Long> getJogosIds() {
    return jogosIds;
  }

  public void setJogosIds(List<Long> jogosIds) {
    this.jogosIds = jogosIds;
  }

  public List<Long> getConquistasIds() {
    return conquistasIds;
  }

  public void setConquistasIds(List<Long> conquistasIds) {
    this.conquistasIds = conquistasIds;
  }

  public List<PontuacaoDto> getPontuacoes() {
    return pontuacoes;
  }

  public void setPontuacoes(List<PontuacaoDto> pontuacoes) {
    this.pontuacoes = pontuacoes;
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  // toString
  @Override
  public String toString() {
    return "CampeonatoPontos: " + this.nome; 
  }
}
