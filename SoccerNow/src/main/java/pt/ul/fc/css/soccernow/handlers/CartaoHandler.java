package pt.ul.fc.css.soccernow.handlers;

import jakarta.persistence.EntityNotFoundException;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pt.ul.fc.css.soccernow.dto.CartaoDto;
import pt.ul.fc.css.soccernow.entities.Cartao;
import pt.ul.fc.css.soccernow.entities.Estatisticas;
import pt.ul.fc.css.soccernow.entities.Jogador;
import pt.ul.fc.css.soccernow.repositories.CartaoRepository;
import pt.ul.fc.css.soccernow.repositories.EstatisticasRepository;
import pt.ul.fc.css.soccernow.repositories.JogadorRepository;

@Service
public class CartaoHandler {

  @Autowired private CartaoRepository cartaoRepository;

  @Autowired private JogadorRepository jogadorRepository;

  @Autowired private EstatisticasRepository estatisticasRepository;

  // Criar novo cartão
  public CartaoDto criarCartao(CartaoDto dto) {
    Cartao cartao = toEntity(dto);
    Cartao salvo = cartaoRepository.save(cartao);
    return toDto(salvo);
  }

  // Atualizar um cartão existente
  public CartaoDto atualizarCartao(Long id, CartaoDto dto) {
    Optional<Cartao> optionalCartao = cartaoRepository.findById(id);
    if (optionalCartao.isEmpty()) {
      throw new EntityNotFoundException("Cartão com ID " + id + " não encontrado.");
    }

    Cartao cartao = optionalCartao.get();

    Jogador jogador =
        jogadorRepository
            .findById(dto.getJogadorId())
            .orElseThrow(
                () ->
                    new EntityNotFoundException(
                        "Jogador com ID " + dto.getJogadorId() + " não encontrado."));

    Estatisticas estatisticas =
        estatisticasRepository
            .findById(dto.getEstatisticasId())
            .orElseThrow(
                () ->
                    new EntityNotFoundException(
                        "Estatísticas com ID " + dto.getEstatisticasId() + " não encontradas."));

    cartao.setCartaoTipo(dto.getCartaoTipo());
    cartao.setJogador(jogador);
    cartao.setEstatisticas(estatisticas);

    Cartao atualizado = cartaoRepository.save(cartao);
    return toDto(atualizado);
  }

  // Remover cartão por ID
  public void removerCartao(Long id) {
    cartaoRepository.deleteById(id);
  }

  // Obter cartão por ID
  public CartaoDto procurarCartao(Long id) {
    return cartaoRepository.findById(id).map(this::toDto).orElse(null);
  }

  // Converte entidade para DTO
  public CartaoDto toDto(Cartao cartao) {
    if (cartao == null) return null;
    CartaoDto dto = new CartaoDto();
    dto.setPkId(cartao.getId());
    dto.setCartaoTipo(cartao.getCartaoTipo());
    dto.setJogadorId(cartao.getJogador().getPkId());
    dto.setEstatisticasId(cartao.getEstatisticas().getId());
    return dto;
  }

  // Converte DTO para entidade
  public Cartao toEntity(CartaoDto dto) {
    if (dto == null) return null;

    Jogador jogador =
        jogadorRepository
            .findById(dto.getJogadorId())
            .orElseThrow(
                () ->
                    new EntityNotFoundException(
                        "Jogador com ID " + dto.getJogadorId() + " não encontrado."));

    Estatisticas estatisticas =
        estatisticasRepository
            .findById(dto.getEstatisticasId())
            .orElseThrow(
                () ->
                    new EntityNotFoundException(
                        "Estatísticas com ID " + dto.getEstatisticasId() + " não encontradas."));

    Cartao cartao = new Cartao();
    cartao.setId(dto.getPkId()); // Pode ser null para criar novo
    cartao.setCartaoTipo(dto.getCartaoTipo());
    cartao.setJogador(jogador);
    cartao.setEstatisticas(estatisticas);

    return cartao;
  }
}
