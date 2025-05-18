package pt.ul.fc.css.soccernow.dto;

import java.time.LocalDate;
import java.util.List;
import pt.ul.fc.css.soccernow.entities.*;

public class JogoDto {

  private Long id;
  private LocalDate date;
  private boolean isAmigavel;
  private Long equipaCasaId;
  private Long equipaForaId;
  private Long arbitroPrincipalId;
  private List<Long> arbitrosIds;
  private Long estatisticasId;

  public JogoDto() {}

  public static JogoDto fromEntity(Jogo jogo) {
    JogoDto dto = new JogoDto();
    dto.setId(jogo.getId());
    dto.setDate(jogo.getDate());
    dto.setAmigavel(jogo.isAmigavel());

    return dto;
  }

  public Jogo toEntity() {
    return null;
  }

  // Getters e setters

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public LocalDate getDate() {
    return date;
  }

  public void setDate(LocalDate date) {
    this.date = date;
  }

  public boolean isAmigavel() {
    return isAmigavel;
  }

  public void setAmigavel(boolean amigavel) {
    isAmigavel = amigavel;
  }

  public Long getEquipaCasaId() {
    return equipaCasaId;
  }

  public void setEquipaCasaId(Long equipaCasaId) {
    this.equipaCasaId = equipaCasaId;
  }

  public Long getEquipaForaId() {
    return equipaForaId;
  }

  public void setEquipaForaId(Long equipaForaId) {
    this.equipaForaId = equipaForaId;
  }

  public Long getArbitroPrincipalId() {
    return arbitroPrincipalId;
  }

  public void setArbitroPrincipalId(Long arbitroPrincipalId) {
    this.arbitroPrincipalId = arbitroPrincipalId;
  }

  public List<Long> getArbitrosIds() {
    return arbitrosIds;
  }

  public void setArbitrosIds(List<Long> arbitrosIds) {
    this.arbitrosIds = arbitrosIds;
  }

  public Long getEstatisticasId() {
    return estatisticasId;
  }

  public void setEstatisticasId(Long estatisticasId) {
    this.estatisticasId = estatisticasId;
  }
}
