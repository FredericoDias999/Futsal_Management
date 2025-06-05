package pt.ul.fc.di.css.javafxexample.dto;

public class PontuacaoDto {
  private Long equipaId;
  private String equipaName;
  private Integer pontos;

  public PontuacaoDto() {}

  public PontuacaoDto(Long equipaId, Integer pontos) {
    this.equipaId = equipaId;
    this.pontos = pontos;
  }

  public PontuacaoDto(Long equipaId, String equipaName, Integer pontos) {
    this.equipaId = equipaId;
    this.equipaName = equipaName;
    this.pontos = pontos;
  }

  // Getters and setters

  public Long getEquipaId() {
    return equipaId;
  }

  public void setEquipaId(Long equipaId) {
    this.equipaId = equipaId;
  }

  public Integer getPontos() {
    return pontos;
  }

  public void setPontos(Integer pontos) {
    this.pontos = pontos;
  }

  public String getEquipaName() {
    return equipaName;
  }

  public void setEquipaName(String equipaName) {
    this.equipaName = equipaName;
  }

  @Override
  public String toString() {
    return this.equipaName + ": " + this.pontos;
  }

}
