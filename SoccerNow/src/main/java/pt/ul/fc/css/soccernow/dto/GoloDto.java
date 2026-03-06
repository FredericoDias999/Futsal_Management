package pt.ul.fc.css.soccernow.dto;

import pt.ul.fc.css.soccernow.entities.EquipaTipo;
import pt.ul.fc.css.soccernow.entities.Golo;

public class GoloDto {
  private Long id;
  private int minuteScored;
  private Long jogadorId;
  private Long estatisticasId;

  private EquipaTipo equipaTipo;

  public GoloDto() {}

  public static GoloDto fromEntity(Golo golo) {
    GoloDto dto = new GoloDto();
    dto.setId(golo.getId());
    dto.setMinuteScored(golo.getMinuteScored());
    dto.setJogadorId(golo.getJogador().getId());
    dto.setEstatisticasId(golo.getEstatisticas().getId());
    return dto;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Long getId() {
    return id;
  }

  public int getMinuteScored() {
    return minuteScored;
  }

  public void setMinuteScored(int minuteScored) {
    this.minuteScored = minuteScored;
  }

  public Long getJogadorId() {
    return jogadorId;
  }

  public void setJogadorId(Long jogadorId) {
    this.jogadorId = jogadorId;
  }

  public Long getEstatisticasId() {
    return estatisticasId;
  }

  public void setEstatisticasId(Long estatisticasId) {
    this.estatisticasId = estatisticasId;
  }

  public EquipaTipo getEquipaTipo() {
    return equipaTipo;
  }

  public void setEquipaTipo(EquipaTipo equipaTipo) {
    this.equipaTipo = equipaTipo;
  }
}
