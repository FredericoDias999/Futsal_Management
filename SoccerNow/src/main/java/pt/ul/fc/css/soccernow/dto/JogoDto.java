package pt.ul.fc.css.soccernow.dto;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

import pt.ul.fc.css.soccernow.entities.Campo;
import pt.ul.fc.css.soccernow.entities.Jogo;
import pt.ul.fc.css.soccernow.entities.Turno;
import pt.ul.fc.css.soccernow.mappers.EstatisticasMapper;

public class JogoDto {

  private Long id;
  @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
  private LocalDate date;
  private boolean isAmigavel;
  private TitularDto titularCasa;
  private TitularDto titularFora;
  private ArbitroDto arbitroPrincipal;
  private List<ArbitroDto> arbitros;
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
    dto.setConcluido(jogo.isConcluido());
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

  public TitularDto getTitularCasa() {
    return titularCasa;
  }

  public void setTitularCasa(TitularDto titularCasa) {
    this.titularCasa = titularCasa;
  }

  public TitularDto getTitularFora() {
    return titularFora;
  }

  public void setTitularFora(TitularDto titularFora) {
    this.titularFora = titularFora;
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
