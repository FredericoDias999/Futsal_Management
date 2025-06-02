package pt.ul.fc.css.soccernow.dto;

import java.util.List;
import pt.ul.fc.css.soccernow.entities.Estatisticas;

public class EstatisticasDto {

  private Long id;
  private Long jogoId;
  private List<GoloDto> golos;
  private List<CartaoDto> cartoes;
  private Long vencedorId;
  private int golosCasa;
  private int golosFora;

  public EstatisticasDto() {}

  public static EstatisticasDto fromEntity(Estatisticas estatisticas) {
    EstatisticasDto dto = new EstatisticasDto();
    dto.setId(estatisticas.getId());
    dto.setJogoId(estatisticas.getJogo().getId());
    dto.setGolos(estatisticas.getGolos().stream().map(GoloDto::fromEntity).toList());
    dto.setCartoes(estatisticas.getCartoes().stream().map(CartaoDto::fromEntity).toList());
    dto.setVencedorId(
        estatisticas.getVencedor() != null ? estatisticas.getVencedor().getId() : null);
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

  public Long getVencedorId() {
    return vencedorId;
  }

  public void setVencedorId(Long vencedorId) {
    this.vencedorId = vencedorId;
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
