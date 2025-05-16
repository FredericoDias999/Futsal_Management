package pt.ul.fc.css.soccernow.dto;

import pt.ul.fc.css.soccernow.entities.Cartao;
import pt.ul.fc.css.soccernow.entities.CartaoTipo;

public class CartaoDto {

    private Long pkID;
    private CartaoTipo cartaoTipo;
    private Long jogador;
    private Long estatisticasId;


    public CartaoDto() {}

    public Long getPkID() { return pkID; }
    public void setPkID(Long pkID) { this.pkID = pkID; }

    public CartaoTipo getCartaoTipo() { return cartaoTipo; }
    public void setCartaoTipo(CartaoTipo cartaoTipo) { this.cartaoTipo = cartaoTipo; }

    public Long getJogadorId() { return jogador; }
    public void setJogadorId(Long jogador) { this.jogador = jogador; }

    public Long getEstatisticasId() { return estatisticasId; }
    public void setEstatisticasId(Long estatisticasId) { this.estatisticasId = estatisticasId; }


}
