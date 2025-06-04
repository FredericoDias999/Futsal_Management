package pt.ul.fc.css.soccernow.handlers;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import pt.ul.fc.css.soccernow.dto.CartaoDto;
import pt.ul.fc.css.soccernow.dto.EstatisticasDto;
import pt.ul.fc.css.soccernow.dto.GoloDto;
import pt.ul.fc.css.soccernow.entities.*;
import pt.ul.fc.css.soccernow.mappers.CartaoMapper;
import pt.ul.fc.css.soccernow.mappers.EstatisticasMapper;
import pt.ul.fc.css.soccernow.repositories.EstatisticasRepository;
import pt.ul.fc.css.soccernow.repositories.JogadorRepository;
import pt.ul.fc.css.soccernow.repositories.JogoRepository;
import pt.ul.fc.css.soccernow.repositories.TitularRepository;

@Service
public class EstatisticasHandler extends BaseHandler<Estatisticas, EstatisticasDto> {

  @Autowired private EstatisticasRepository estatisticasRepository;
  @Autowired private JogoRepository jogoRepository;
  @Autowired private JogadorRepository jogadorRepository;
  @Autowired private TitularRepository titularRepository;

  public Estatisticas createEstatisticas(Long jogoId) {
    Optional<Jogo> jogoOpt = jogoRepository.findById(jogoId);
    if (jogoOpt.isPresent()) {
      Jogo jogo = jogoOpt.get();
      Estatisticas estatisticas = new Estatisticas();
      estatisticas.setJogo(jogo);
      jogo.setEstatisticas(estatisticas);
      estatisticasRepository.save(estatisticas);
      jogoRepository.save(jogo);
      return estatisticas;
    } else {
      throw new IllegalArgumentException("Jogo não encontrado com id: " + jogoId);
    }
  }

  public Estatisticas addGolo(Long jogoId, GoloDto goloDto) {
    Optional<Jogo> jogoOpt = jogoRepository.findById(jogoId);

    if (jogoOpt.isPresent()) {
      Jogo jogo = jogoOpt.get();
      Estatisticas estatisticas = jogo.getEstatisticas();

      if (estatisticas == null) {
        throw new IllegalStateException("Estatísticas não encontradas para este jogo.");
      }

      Golo golo = new Golo();
      golo.setMinuteScored(goloDto.getMinuteScored());
      Jogador jogador =
          jogadorRepository
              .findById(goloDto.getJogadorId())
              .orElseThrow(
                  () ->
                      new IllegalArgumentException(
                          "Jogador não encontrado com id: " + goloDto.getJogadorId()));
      golo.setJogador(jogador);
      golo.setEstatisticas(estatisticas);

      estatisticas.addGolo(golo);

      // Update counters based on team
      if (goloDto.getEquipaTipo() == EquipaTipo.CASA) {
        estatisticas.setGolosCasa(estatisticas.getGolosCasa() + 1);
      } else if (goloDto.getEquipaTipo() == EquipaTipo.FORA) {
        estatisticas.setGolosFora(estatisticas.getGolosFora() + 1);
      } else {
        throw new IllegalArgumentException("Equipe do golo não especificada.");
      }

      estatisticasRepository.save(estatisticas);
      return estatisticas;
    } else {
      throw new IllegalArgumentException("Jogo não encontrado com id: " + jogoId);
    }
  }

  public Estatisticas addCartao(Long jogoId, CartaoDto cartaoDto) {
    Optional<Jogo> jogoOpt = jogoRepository.findById(jogoId);

    if (jogoOpt.isPresent()) {
      Jogo jogo = jogoOpt.get();
      Estatisticas estatisticas = jogo.getEstatisticas();
      if (estatisticas == null) {
        throw new IllegalStateException("Estatísticas não encontradas para este jogo.");
      }

      Cartao cartao = CartaoMapper.toEntity(cartaoDto, estatisticas);

      estatisticas.addCartao(cartao);
      estatisticasRepository.save(estatisticas);
      return estatisticas;
    } else {
      throw new IllegalArgumentException("Jogo não encontrado com id: " + jogoId);
    }
  }

  public EstatisticasDto updateResult(Long jogoId, ResultadoJogo resultado) {
    Optional<Jogo> jogoOpt = jogoRepository.findById(jogoId);
    if (jogoOpt.isPresent()) {
      Jogo jogo = jogoOpt.get();
      Estatisticas estatisticas = jogo.getEstatisticas();
      if (estatisticas == null) {
        throw new IllegalStateException("Estatísticas não encontradas para este jogo.");
      }
      jogo.setConcluido(true);
      jogoRepository.save(jogo);
      estatisticas.setResultado(resultado);
      estatisticasRepository.save(estatisticas);
      return EstatisticasMapper.toDto(estatisticas);
    } else {
      throw new IllegalArgumentException("Jogo não encontrado com id: " + jogoId);
    }
  }

  @Override
  protected JpaRepository<Estatisticas, Long> getRepository() {
    return estatisticasRepository;
  }

  @Override
  protected EstatisticasDto toDto(Estatisticas entity) {
    return EstatisticasDto.fromEntity(entity);
  }

  public EstatisticasDto convertToDto(Estatisticas estatisticas) {
    return toDto(estatisticas);
  }

  @Override
  protected Estatisticas toEntity(EstatisticasDto dto) {
    Estatisticas estatisticas = new Estatisticas();
    estatisticas.setId(dto.getId());
    estatisticas.setGolosCasa(dto.getGolosCasa());
    estatisticas.setGolosFora(dto.getGolosFora());
    return estatisticas;
  }

  @Override
  protected void updateEntityFields(Estatisticas entity, EstatisticasDto dto) {
    entity.setId(dto.getId());

    List<Golo> golos =
        dto.getGolos().stream()
            .map(
                goloDto -> {
                  Golo golo = new Golo();
                  golo.setMinuteScored(goloDto.getMinuteScored());
                  golo.setEstatisticas(entity);
                  Jogador jogador =
                      jogadorRepository
                          .findById(goloDto.getJogadorId())
                          .orElseThrow(
                              () ->
                                  new IllegalArgumentException(
                                      "Jogador não encontrado com id: " + goloDto.getJogadorId()));
                  golo.setJogador(jogador);
                  return golo;
                })
            .toList();
    entity.setGolos(golos);

    entity.setGolosCasa(dto.getGolosCasa());
    entity.setGolosFora(dto.getGolosFora());

    List<Cartao> cartoes =
        dto.getCartoes().stream()
            .map(
                cartaoDto -> {
                  Cartao cartao = new Cartao();
                  cartao.setEstatisticas(entity);
                  Jogador jogador =
                      jogadorRepository
                          .findById(cartaoDto.getJogadorId())
                          .orElseThrow(
                              () ->
                                  new IllegalArgumentException(
                                      "Jogador não encontrado com id: "
                                          + cartaoDto.getJogadorId()));
                  cartao.setJogador(jogador);
                  cartao.setCartaoTipo(cartaoDto.getCartaoTipo());
                  return cartao;
                })
            .toList();
    entity.setCartoes(cartoes);

    entity.setResultado(dto.getResultado());

    Jogo jogo =
        jogoRepository
            .findById(dto.getJogoId())
            .orElseThrow(
                () ->
                    new IllegalArgumentException("Jogo não encontrado com id: " + dto.getJogoId()));
    entity.setJogo(jogo);
  }

  public EstatisticasDto getEstatisticasByJogoId(Long jogoId) {
    Optional<Jogo> jogoOpt = jogoRepository.findById(jogoId);
    if (jogoOpt.isEmpty() || jogoOpt.get().getEstatisticas() == null) {
      return null;
    }
    return toDto(jogoOpt.get().getEstatisticas());
  }
}
