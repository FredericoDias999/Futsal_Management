package pt.ul.fc.css.soccernow.dto;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import pt.ul.fc.css.soccernow.entities.*;

public class JogoDto {

  private Long pkID;
  private LocalDate date;
  private LocalTime time;

  private TitularDto equipaCasa; // mudar para TitularDto
  private TitularDto equipaFora; // mudar para TitularDto

  private ArbitroDto arbitroPrincipal;
  private List<ArbitroDto> arbitros;
  private EstatisticasDto estatisticas;

  public JogoDto() {}

  public Jogo toEntity() {
    return null;
  }

  // Getters e setters

  public Long getPkID() {
    return pkID;
  }

  public void setPkID(Long pkID) {
    this.pkID = pkID;
  }

  public LocalDate getDate() {
    return date;
  }

  public void setDate(LocalDate date) {
    this.date = date;
  }

  public LocalTime getTime() {
    return time;
  }

  public void setTime(LocalTime time) {
    this.time = time;
  }

  public TitularDto getEquipaCasa() {
    return equipaCasa;
  }

  public void setEquipaCasa(TitularDto equipaCasa) {
    this.equipaCasa = equipaCasa;
  }

  public TitularDto getEquipaFora() {
    return equipaFora;
  }

  public void setEquipaFora(TitularDto equipaFora) {
    this.equipaFora = equipaFora;
  }

  public ArbitroDto getArbitroPrincipal() {
    return arbitroPrincipal;
  }

  public void setArbitroPrincipal(ArbitroDto arbitroPrincipal) {
    this.arbitroPrincipal = arbitroPrincipal;
  }

  public List<ArbitroDto> getArbitros() {
    return arbitros;
  }

  public void setArbitros(List<ArbitroDto> arbitros) {
    this.arbitros = arbitros;
  }

  public EstatisticasDto getEstatisticas() {
    return estatisticas;
  }

  public void setEstatisticas(EstatisticasDto estatisticas) {
    this.estatisticas = estatisticas;
  }
}
