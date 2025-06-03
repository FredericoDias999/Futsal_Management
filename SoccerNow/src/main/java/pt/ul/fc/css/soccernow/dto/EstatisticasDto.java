package pt.ul.fc.css.soccernow.dto;

import java.util.ArrayList;
import java.util.List;
import pt.ul.fc.css.soccernow.entities.Estatisticas;
import pt.ul.fc.css.soccernow.entities.ResultadoJogo;

public class EstatisticasDto {

  private Long id;
  private Long jogoId;
  private List<GoloDto> golos = new ArrayList<>();
  private List<CartaoDto> cartoes = new ArrayList<>();
  private ResultadoJogo resultado;
  private int golosCasa;
  private int golosFora;

  public EstatisticasDto() {}

  public static EstatisticasDto fromEntity(Estatisticas estatisticas) {
    EstatisticasDto dto = new EstatisticasDto();
    dto.setId(estatisticas.getId());
    dto.setJogoId(estatisticas.getJogo().getId());
    dto.setGolos(estatisticas.getGolos().stream().map(GoloDto::fromEntity).toList());
    dto.setCartoes(estatisticas.getCartoes().stream().map(CartaoDto::fromEntity).toList());

    dto.setGolosCasa(estatisticas.getGolosCasa());
    dto.setGolosFora(estatisticas.getGolosFora());
    return dto;
  }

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
