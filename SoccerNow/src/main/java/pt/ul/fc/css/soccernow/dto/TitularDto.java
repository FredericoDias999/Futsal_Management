package pt.ul.fc.css.soccernow.dto;

import java.util.List;

public class TitularDto {
  private Long id;
  private List<Long> titularesIds;
  private Long gkId;

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public List<Long> getTitularesId() {
    return titularesIds;
  }

  public void setTitularesId(List<Long> titularesIds) {
    this.titularesIds = titularesIds;
  }

  public Long getGkId() {
    return gkId;
  }

  public void setGkId(Long gkId) {
    this.gkId = gkId;
  }
}
