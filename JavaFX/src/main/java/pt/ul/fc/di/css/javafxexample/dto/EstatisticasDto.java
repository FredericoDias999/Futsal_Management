package pt.ul.fc.di.css.javafxexample.dto;

import java.util.ArrayList;
import java.util.List;

import pt.ul.fc.di.css.javafxexample.models.ResultadoJogo;

public class EstatisticasDto {

  private Long id;
  private Long jogoId;
  private List<GoloDto> golos = new ArrayList<>();
  private List<CartaoDto> cartoes = new ArrayList<>();
  private ResultadoJogo resultado;
  private int golosCasa;
  private int golosFora;

  public EstatisticasDto() {}

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Long getJogoId() {
    return jogoId;
  }

  public void setJogoId(Long jogoId) {
    this.jogoId = jogoId;
  }

  public List<GoloDto> getGolos() {
    return golos;
  }

  public void setGolos(List<GoloDto> golos) {
    this.golos = golos;
  }

  public List<CartaoDto> getCartoes() {
    return cartoes;
  }

  public void setCartoes(List<CartaoDto> cartoes) {
    this.cartoes = cartoes;
  }

  public ResultadoJogo getResultado() {
    return resultado;
  }

  public void setResultado(ResultadoJogo resultado) {
    this.resultado = resultado;
  }

  public int getGolosCasa() {
    return golosCasa;
  }

  public void setGolosCasa(int golosCasa) {
    this.golosCasa = golosCasa;
  }

  public int getGolosFora() {
    return golosFora;
  }

  public void setGolosFora(int golosFora) {
    this.golosFora = golosFora;
  }
}
