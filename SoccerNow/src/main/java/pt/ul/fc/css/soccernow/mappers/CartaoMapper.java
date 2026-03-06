package pt.ul.fc.css.soccernow.mappers;

import pt.ul.fc.css.soccernow.dto.CartaoDto;
import pt.ul.fc.css.soccernow.entities.Arbitro;
import pt.ul.fc.css.soccernow.entities.Cartao;
import pt.ul.fc.css.soccernow.entities.Estatisticas;
import pt.ul.fc.css.soccernow.entities.Jogador;

public class CartaoMapper {

  public static CartaoDto toDto(Cartao cartao) {
    if (cartao == null) return null;

    CartaoDto dto = new CartaoDto();
    dto.setId(cartao.getId());
    dto.setCartaoTipo(cartao.getCartaoTipo());
    dto.setJogadorId(cartao.getJogador() != null ? cartao.getJogador().getId() : null);
    dto.setArbitroId(cartao.getArbitro() != null ? cartao.getArbitro().getId() : null);
    dto.setEstatisticasId(
        cartao.getEstatisticas() != null ? cartao.getEstatisticas().getId() : null);

    return dto;
  }

  public static Cartao toEntity(CartaoDto dto, Estatisticas estatisticas) {
    if (dto == null) return null;

    Cartao cartao = new Cartao();
    cartao.setId(dto.getId());
    cartao.setCartaoTipo(dto.getCartaoTipo());

    if (dto.getJogadorId() != null) {
      Jogador jogador = new Jogador();
      jogador.setId(dto.getJogadorId());
      cartao.setJogador(jogador);
    }

    if (dto.getArbitroId() != null) {
      Arbitro arbitro = new Arbitro();
      arbitro.setId(dto.getArbitroId());
      cartao.setArbitro(arbitro);
    }

    cartao.setEstatisticas(estatisticas);

    return cartao;
  }
}
