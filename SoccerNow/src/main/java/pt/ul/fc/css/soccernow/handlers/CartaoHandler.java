package pt.ul.fc.css.soccernow.handlers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pt.ul.fc.css.soccernow.dto.CartaoDto;
import pt.ul.fc.css.soccernow.entities.Arbitro;
import pt.ul.fc.css.soccernow.entities.Cartao;
import pt.ul.fc.css.soccernow.entities.Estatisticas;
import pt.ul.fc.css.soccernow.entities.Jogador;
import pt.ul.fc.css.soccernow.repositories.ArbitroRepository;
import pt.ul.fc.css.soccernow.repositories.CartaoRepository;
import pt.ul.fc.css.soccernow.repositories.EstatisticasRepository;
import pt.ul.fc.css.soccernow.repositories.JogadorRepository;

@Service
public class CartaoHandler extends BaseHandler<Cartao, CartaoDto> {

  @Autowired private CartaoRepository cartaoRepository;

  @Autowired private JogadorRepository jogadorRepository;

  @Autowired private ArbitroRepository arbitroRepository;

  @Autowired private EstatisticasRepository estatisticasRepository;

  @Override
  protected CartaoRepository getRepository() {
    return cartaoRepository;
  }

  @Override
  protected CartaoDto toDto(Cartao entity) {
    return CartaoDto.fromEntity(entity);
  }

  @Override
  protected Cartao toEntity(CartaoDto dto) {
    Jogador jogador =
        jogadorRepository
            .findById(dto.getJogadorId())
            .orElseThrow(
                () ->
                    new IllegalArgumentException(
                        "Jogador com ID " + dto.getJogadorId() + " não encontrado."));

    Arbitro arbitro =
        arbitroRepository
            .findById(dto.getArbitroId())
            .orElseThrow(
                () ->
                    new IllegalArgumentException(
                        "Arbitro com ID " + dto.getArbitroId() + " não encontrado."));

    Estatisticas estatisticas =
        estatisticasRepository
            .findById(dto.getEstatisticasId())
            .orElseThrow(
                () ->
                    new IllegalArgumentException(
                        "Estatisticas com ID " + dto.getEstatisticasId() + " não encontrado."));

    Cartao cartao = new Cartao();
    cartao.setId(dto.getId());
    cartao.setJogador(jogador);
    cartao.setArbitro(arbitro);
    cartao.setEstatisticas(estatisticas);
    cartao.setCartaoTipo(dto.getCartaoTipo());

    return cartao;
  }

  @Override
  protected void updateEntityFields(Cartao cartao, CartaoDto dto) {
    cartao.setCartaoTipo(dto.getCartaoTipo());
    cartao.setJogador(jogadorRepository.getReferenceById(dto.getJogadorId()));
  }
}
