package pt.ul.fc.css.soccernow.dto;

import java.util.ArrayList;
import java.util.List;
import pt.ul.fc.css.soccernow.entities.*;

public class CampeonatoPontosDto {

  private Long id;

  private String nome;
  private List<Long> equipasIds = new ArrayList<>();
  private List<Long> jogosIds = new ArrayList<>();
  private List<Long> conquistasIds = new ArrayList<>();

  private List<PontuacaoDto> pontuacoes = new ArrayList<>();

  // Constructors
  public CampeonatoPontosDto() {}

  public CampeonatoPontosDto(
      Long id,
      List<Long> equipasIds,
      List<Long> jogosIds,
      List<Long> conquistasIds,
      List<PontuacaoDto> pontuacoes) {
    this.id = id;
    this.equipasIds = equipasIds;
    this.jogosIds = jogosIds;
    this.conquistasIds = conquistasIds;
    this.pontuacoes = pontuacoes;
  }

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

  public static CampeonatoPontosDto fromEntity(CampeonatoPontos entity) {

    CampeonatoPontosDto campeonatoPontosDto = new CampeonatoPontosDto();
    campeonatoPontosDto.setId(entity.getId());

    campeonatoPontosDto.setNome(entity.getNome());

    campeonatoPontosDto.setPontuacoes(
        entity.getPontuacoes().stream()
            .map(p -> new PontuacaoDto(p.getEquipaId(), p.getPontos()))
            .toList());

    campeonatoPontosDto.setEquipasIds(entity.getEquipas().stream().map(Equipa::getId).toList());

    campeonatoPontosDto.setConquistasIds(
        entity.getConquistas().stream().map(Conquista::getId).toList());

    campeonatoPontosDto.setJogosIds(entity.getJogos().stream().map(Jogo::getId).toList());

    return campeonatoPontosDto;
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }
}
