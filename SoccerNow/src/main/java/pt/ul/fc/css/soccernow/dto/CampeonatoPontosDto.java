package pt.ul.fc.css.soccernow.dto;

import java.util.List;
import pt.ul.fc.css.soccernow.entities.*;

public class CampeonatoPontosDto {

  private Long id;
  private List<Long> equipaIds;
  private List<Long> jogoIds;
  private List<Long> conquistaIds;

  private List<PontuacaoDto> pontuacoes;

  // Constructors
  public CampeonatoPontosDto() {}

  public CampeonatoPontosDto(
      Long id,
      List<Long> equipaIds,
      List<Long> jogoIds,
      List<Long> conquistaIds,
      List<PontuacaoDto> pontuacoes) {
    this.id = id;
    this.equipaIds = equipaIds;
    this.jogoIds = jogoIds;
    this.conquistaIds = conquistaIds;
    this.pontuacoes = pontuacoes;
  }

  // Getters and setters
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public List<Long> getEquipaIds() {
    return equipaIds;
  }

  public void setEquipaIds(List<Long> equipaIds) {
    this.equipaIds = equipaIds;
  }

  public List<Long> getJogoIds() {
    return jogoIds;
  }

  public void setJogoIds(List<Long> jogoIds) {
    this.jogoIds = jogoIds;
  }

  public List<Long> getConquistaIds() {
    return conquistaIds;
  }

  public void setConquistaIds(List<Long> conquistaIds) {
    this.conquistaIds = conquistaIds;
  }

  public List<PontuacaoDto> getPontuacoes() {
    return pontuacoes;
  }

  public void setPontuacoes(List<PontuacaoDto> pontuacoes) {
    this.pontuacoes = pontuacoes;
  }

  public static CampeonatoPontosDto fromEntity(CampeonatoPontos entity) {
    List<Long> equipaIds = entity.getEquipas().stream().map(Equipa::getId).toList();

    List<Long> jogoIds = entity.getJogos().stream().map(Jogo::getId).toList();

    List<Long> conquistaIds = entity.getConquistas().stream().map(Conquista::getId).toList();

    List<PontuacaoDto> pontuacoes =
        entity.getPontuacoes().stream()
            .map(p -> new PontuacaoDto(p.getEquipaId(), p.getPontos()))
            .toList();

    return new CampeonatoPontosDto(entity.getId(), equipaIds, jogoIds, conquistaIds, pontuacoes);
  }
}
