package pt.ul.fc.css.soccernow.dto;

import pt.ul.fc.css.soccernow.entities.Conquista;
import pt.ul.fc.css.soccernow.entities.Conquista.PosicaoPodio;

public class ConquistaDto {

  private Long id;
  private PosicaoPodio posicao;
  private Long campeonatoId;

  private Long equipaId;

  // Constructors
  public ConquistaDto() {}

  public ConquistaDto(Long id, PosicaoPodio posicao, Long campeonatoId) {
    this.id = id;
    this.posicao = posicao;
    this.campeonatoId = campeonatoId;
  }

  // Getters and Setters
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Long getEquipaId() {
    return equipaId;
  }

  public void setEquipaId(Long equipaId) {
    this.equipaId = equipaId;
  }

  public PosicaoPodio getPosicao() {
    return posicao;
  }

  public void setPosicao(PosicaoPodio posicao) {
    this.posicao = posicao;
  }

  public Long getCampeonatoId() {
    return campeonatoId;
  }

  public void setCampeonatoId(Long campeonatoId) {
    this.campeonatoId = campeonatoId;
  }
  public static ConquistaDto fromEntity(Conquista conquista) {
  if (conquista == null) return null;

  ConquistaDto dto = new ConquistaDto();
  dto.setId(conquista.getId());
  dto.setPosicao(conquista.getPosicao());
  
  if (conquista.getCampeonato() != null) {
    dto.setCampeonatoId(conquista.getCampeonato().getId());
  }

  return dto;
}
}
