package pt.ul.fc.css.soccernow.dto;

import pt.ul.fc.css.soccernow.entities.Estatisticas;
import pt.ul.fc.css.soccernow.entities.Golo;
import pt.ul.fc.css.soccernow.entities.Jogador;

public class GoloDto {
    private Long pkID;
    private int minuteScored;
    private JogadorDto jogador;
    private EstatisticasDto estatisticas;

    public void setPkID(Long pkID) { this.pkID = pkID; }
    public Long getId() { return pkID; }

    public int getMinuteScored() { return minuteScored; }
    public void setMinuteScored(int minuteScored) { this.minuteScored = minuteScored; }

    public JogadorDto getJogadorId() { return jogador; }
    public void setJogadorId(JogadorDto jogador) { this.jogador = jogador; }

    public EstatisticasDto getEstatisticasId() { return estatisticas; }
    public void setEstatisticasId(EstatisticasDto estatisticas) { this.estatisticas = estatisticas; }

}
