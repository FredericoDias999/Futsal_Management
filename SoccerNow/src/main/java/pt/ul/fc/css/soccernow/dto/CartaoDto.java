package pt.ul.fc.css.soccernow.dto;

import pt.ul.fc.css.soccernow.entities.Cartao;
import pt.ul.fc.css.soccernow.entities.CartaoTipo;

public class CartaoDto {

  private Long id;
  private CartaoTipo cartaoTipo;
  private Long jogadorId;

  private Long arbitroId;
  private Long estatisticasId;

  public CartaoDto() {}

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public CartaoTipo getCartaoTipo() {
    return cartaoTipo;
  }

  public void setCartaoTipo(CartaoTipo cartaoTipo) {
    this.cartaoTipo = cartaoTipo;
  }

  public Long getJogadorId() {
    return jogadorId;
  }

  public void setJogadorId(Long jogadorId) {
    this.jogadorId = jogadorId;
  }

  public Long getEstatisticasId() {
    return estatisticasId;
  }

  public void setEstatisticasId(Long estatisticasId) {
    this.estatisticasId = estatisticasId;
  }

  public Long getArbitroId() {
    return arbitroId;
  }

  public void setArbitroId(Long arbitroId) {
    this.arbitroId = arbitroId;
  }

  public static CartaoDto fromEntity(Cartao cartao) {
    CartaoDto dto = new CartaoDto();
    dto.setId(cartao.getId());
    dto.setCartaoTipo(cartao.getCartaoTipo());
    dto.setJogadorId(cartao.getJogador().getId());
    dto.setArbitroId(cartao.getArbitro().getId());
    dto.setEstatisticasId(cartao.getEstatisticas().getId());
    return dto;
  }
}
