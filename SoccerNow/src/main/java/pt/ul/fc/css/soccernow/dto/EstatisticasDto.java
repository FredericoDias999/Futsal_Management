package pt.ul.fc.css.soccernow.dto;

import pt.ul.fc.css.soccernow.entities.Estatisticas;

import java.util.List;

public class EstatisticasDto {

    private Long pkID;
    private JogoDto jogo;
    private List<GoloDto> golos;
    private List<CartaoDto> cartoes;
    private Long vencedorId;
    private int golosCasa;
    private int golosFora;


    public Long getPkID() { return pkID; }
    public void setPkID(Long pkID) { this.pkID = pkID; }

    public JogoDto getJogo() { return jogo; }
    public void setJogo(JogoDto jogo) { this.jogo = jogo; }

    public List<GoloDto> getGolos() { return golos; }
    public void setGolos(List<GoloDto> golos) { this.golos = golos; }

    public List<CartaoDto> getCartoes() { return cartoes; }
    public void setCartoes(List<CartaoDto> cartoes) { this.cartoes = cartoes; }

    public Long getVencedorId() { return vencedorId; }
    public void setVencedorId(Long vencedorId) { this.vencedorId = vencedorId; }

    public int getGolosA() { return golosCasa; }
    public void setGolosA(int golosCasa) { this.golosCasa = golosCasa; }

    public int getGolosB() { return golosFora; }
    public void setGolosB(int golosFora) { this.golosFora = golosFora; }

}
