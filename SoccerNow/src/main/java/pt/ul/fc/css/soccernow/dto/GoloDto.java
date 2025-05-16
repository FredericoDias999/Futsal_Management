package pt.ul.fc.css.soccernow.dto;

public class GoloDto {
  private Long pkId;
  private int minuteScored;
  private JogadorDto jogador;
  private EstatisticasDto estatisticas;

  public void setPkId(Long pkId) {
    this.pkId = pkId;
  }

  public Long getPkId() {
    return pkId;
  }

  public int getMinuteScored() {
    return minuteScored;
  }

  public void setMinuteScored(int minuteScored) {
    this.minuteScored = minuteScored;
  }

  public JogadorDto getJogador() {
    return jogador;
  }

  public void setJogador(JogadorDto jogador) {
    this.jogador = jogador;
  }

  public EstatisticasDto getEstatisticas() {
    return estatisticas;
  }

  public void setEstatisticas(EstatisticasDto estatisticas) {
    this.estatisticas = estatisticas;
  }
}
