package pt.ul.fc.di.css.javafxexample.dto;

import pt.ul.fc.di.css.javafxexample.models.CartaoTipo;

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

}
