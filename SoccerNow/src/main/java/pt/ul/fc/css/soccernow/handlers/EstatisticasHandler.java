package pt.ul.fc.css.soccernow.handlers;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import pt.ul.fc.css.soccernow.dto.CartaoDto;
import pt.ul.fc.css.soccernow.dto.EstatisticasDto;
import pt.ul.fc.css.soccernow.dto.GoloDto;
import pt.ul.fc.css.soccernow.entities.Cartao;
import pt.ul.fc.css.soccernow.entities.Estatisticas;
import pt.ul.fc.css.soccernow.entities.Golo;
import pt.ul.fc.css.soccernow.entities.Jogador;
import pt.ul.fc.css.soccernow.entities.Jogo;
import pt.ul.fc.css.soccernow.entities.Titular;
import pt.ul.fc.css.soccernow.repositories.EstatisticasRepository;
import pt.ul.fc.css.soccernow.repositories.JogadorRepository;
import pt.ul.fc.css.soccernow.repositories.JogoRepository;
import pt.ul.fc.css.soccernow.repositories.TitularRepository;

@Service
public class EstatisticasHandler extends BaseHandler<Estatisticas, EstatisticasDto> {

  private EstatisticasRepository estatisticasRepository;
  private JogoRepository jogoRepository;
  private JogadorRepository jogadorRepository;
  private TitularRepository equipaDeJogoRepository;

  @Autowired
  public EstatisticasHandler(
      EstatisticasRepository estatisticasRepository,
      JogoRepository jogoRepository,
      TitularRepository equipaDeJogoRepository) {
    this.estatisticasRepository = estatisticasRepository;
    this.jogoRepository = jogoRepository;
    this.equipaDeJogoRepository = equipaDeJogoRepository;
  }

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

  public Estatisticas addGolos(Long jogoId, List<GoloDto> golosDto) {
    Optional<Jogo> jogoOpt = jogoRepository.findById(jogoId);
    if (jogoOpt.isPresent()) {
      Jogo jogo = jogoOpt.get();
      Estatisticas estatisticas = jogo.getEstatisticas();
      if (estatisticas == null) {
        throw new IllegalStateException("Estatísticas não encontradas para este jogo.");
      }
      List<Golo> golos =
          golosDto.stream()
              .map(
                  goloDto -> {
                    Golo golo = new Golo();
                    golo.setMinuteScored(goloDto.getMinuteScored());
                    golo.setEstatisticas(estatisticas);
                    Jogador jogador =
                        jogadorRepository
                            .findById(goloDto.getJogadorId())
                            .orElseThrow(
                                () ->
                                    new IllegalArgumentException(
                                        "Jogador não encontrado com id: "
                                            + goloDto.getJogadorId()));
                    golo.setJogador(jogador);
                    return golo;
                  })
              .toList();
      estatisticas.setGolos(golos);
      estatisticasRepository.save(estatisticas);
      return estatisticas;
    } else {
      throw new IllegalArgumentException("Jogo não encontrado com id: " + jogoId);
    }
  }

  public Estatisticas addCartoes(Long jogoId, List<CartaoDto> cartoesDto) {
    Optional<Jogo> jogoOpt = jogoRepository.findById(jogoId);
    if (jogoOpt.isPresent()) {
      Jogo jogo = jogoOpt.get();
      Estatisticas estatisticas = jogo.getEstatisticas();
      if (estatisticas == null) {
        throw new IllegalStateException("Estatísticas não encontradas para este jogo.");
      }
      List<Cartao> cartoes =
          cartoesDto.stream()
              .map(
                  cartaoDto -> {
                    Cartao cartao = new Cartao();
                    cartao.setEstatisticas(estatisticas);
                    Jogador jogador =
                        jogadorRepository
                            .findById(cartaoDto.getJogadorId())
                            .orElseThrow(
                                () ->
                                    new IllegalArgumentException(
                                        "Jogador não encontrado com id: "
                                            + cartaoDto.getJogadorId()));
                    cartao.setJogador(jogador);
                    return cartao;
                  })
              .toList();
      estatisticas.setCartoes(cartoes);
      estatisticasRepository.save(estatisticas);
      return estatisticas;
    } else {
      throw new IllegalArgumentException("Jogo não encontrado com id: " + jogoId);
    }
  }

  public Estatisticas setVencedor(Long jogoId, Long vencedorId) {
    Optional<Jogo> jogoOpt = jogoRepository.findById(jogoId);
    if (jogoOpt.isPresent()) {
      Jogo jogo = jogoOpt.get();
      Estatisticas estatisticas = jogo.getEstatisticas();
      if (estatisticas == null) {
        throw new IllegalStateException("Estatísticas não encontradas para este jogo.");
      }
      Optional<Titular> vencedorOpt = equipaDeJogoRepository.findById(vencedorId);
      if (vencedorOpt.isPresent()) {
        Titular vencedor = vencedorOpt.get();
        estatisticas.setVencedor(vencedor);
        estatisticasRepository.save(estatisticas);
        return estatisticas;
      } else {
        throw new IllegalArgumentException("Equipa vencedora não encontrada.");
      }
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

    Titular vencedor =
        equipaDeJogoRepository
            .findById(dto.getVencedorId())
            .orElseThrow(() -> new IllegalArgumentException("Equipa vencedora não encontrada."));
    entity.setVencedor(vencedor);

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
