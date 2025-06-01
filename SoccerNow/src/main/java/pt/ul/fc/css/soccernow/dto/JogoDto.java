package pt.ul.fc.css.soccernow.dto;

import java.time.LocalDate;
import java.util.List;
import pt.ul.fc.css.soccernow.entities.*;
import pt.ul.fc.css.soccernow.mappers.EstatisticasMapper;

public class JogoDto {

  private Long id;
  private LocalDate date;
  private boolean isAmigavel;
  private Long titularCasaId;
  private Long titularForaId;
  private Long arbitroPrincipalId;
  private List<Long> arbitrosIds;
  private EstatisticasDto estatisticas;

  private Campo campo;

  private Turno turno;

  private boolean concluido;

  public JogoDto() {}

  public static JogoDto fromEntity(Jogo jogo) {
    JogoDto dto = new JogoDto();
    dto.setId(jogo.getId());
    dto.setDate(jogo.getDate());
    dto.setAmigavel(jogo.isAmigavel());
    dto.setTurno(jogo.getTurno());
    dto.setCampo(jogo.getCampo());
    dto.setTitularCasaId(jogo.getTitularCasa().getId());
    dto.setTitularForaId(jogo.getTitularFora().getId());
    dto.setArbitroPrincipalId(jogo.getArbitroPrincipal().getId());
    dto.setConcluido(jogo.getConcluido());
    // dto.setArbitrosIds(jogo.getArbitros()); mapear arbitros to arbitors ID
    dto.setEstatisticas(EstatisticasMapper.toDto(jogo.getEstatisticas()));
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

  public Long getTitularCasaId() {
    return titularCasaId;
  }

  public void setTitularCasaId(Long titularCasaId) {
    this.titularCasaId = titularCasaId;
  }

  public Long getTitularForaId() {
    return titularForaId;
  }

  public void setTitularForaId(Long titularForaId) {
    this.titularForaId = titularForaId;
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

  public EstatisticasDto getEstatisticas() {
    return estatisticas;
  }

  public void setEstatisticas(EstatisticasDto estatisticas) {
    this.estatisticas = estatisticas;
  }

  public boolean isConcluido() {
    return concluido;
  }

  public void setConcluido(boolean concluido) {
    this.concluido = concluido;
  }

  public Campo getCampo() {
    return campo;
  }

  public void setCampo(Campo campo) {
    this.campo = campo;
  }

  public Turno getTurno() {
    return turno;
  }

  public void setTurno(Turno turno) {
    this.turno = turno;
  }
}
