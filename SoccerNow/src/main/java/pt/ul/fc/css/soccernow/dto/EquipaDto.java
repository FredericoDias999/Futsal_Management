package pt.ul.fc.css.soccernow.dto;

import java.util.List;

public class EquipaDto {
    private Long pkId;
    private String nome;
    private List<JogadorDto> jogadores;
    private TitularDto equipaInicial;
    //private List<JogoDto> historicoJogos;
    //private List<ConquistaDto> conquistas;

    public EquipaDto() {}

    public EquipaDto(String nome, List<JogadorDto> jogadores) {
        this.nome = nome;
        this.jogadores = jogadores;
    }

    public Long getPkId() {
        return pkId;
    }

    public void setPkId(Long pkId) {
        this.pkId = pkId;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<JogadorDto> getJogadores() {
        return jogadores;
    }

    public void setJogadores(List<JogadorDto> jogadores) {
        this.jogadores = jogadores;
    }

    public TitularDto getEquipaInicial() {
        return equipaInicial;
    }

    public void setEquipaInicial(TitularDto equipaInicial) {
        this.equipaInicial = equipaInicial;
    }

    /*
    public List<JogoDto> getHistoricoJogos() {
        return historicoJogos;
    }

    public void setHistoricoJogos(List<JogoDto> historicoJogos) {
        this.historicoJogos = historicoJogos;
    }

    public List<ConquistaDto> getConquistas() {
        return conquistas;
    }

    public void setConquistas(List<ConquistaDto> conquistas) {
        this.conquistas = conquistas;
    }*/

}
