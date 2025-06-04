package pt.ul.fc.css.soccernow.dto;

import java.util.List;

import pt.ul.fc.css.soccernow.entities.Titular;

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

  public static TitularDto fromEntity(Titular titular) {
  if (titular == null) return null;

  TitularDto dto = new TitularDto();
  dto.setId(titular.getId());

  // Assuming getTitulares() returns a list of Jogador entities
  if (titular.getJogadores() != null) {
    dto.setTitularesId(
      titular.getJogadores().stream()
        .map(j -> j.getId())
        .toList()
    );
  }

  // Assuming getGk() returns a Jogador entity
  if (titular.getGk() != null) {
    dto.setGkId(titular.getGk().getId());
  }

  return dto;
}
}
