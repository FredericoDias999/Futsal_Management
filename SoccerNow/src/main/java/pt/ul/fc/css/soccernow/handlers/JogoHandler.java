package pt.ul.fc.css.soccernow.handlers;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import pt.ul.fc.css.soccernow.dto.*;
import pt.ul.fc.css.soccernow.entities.*;
import pt.ul.fc.css.soccernow.repositories.ArbitroRepository;
import pt.ul.fc.css.soccernow.repositories.EstatisticasRepository;
import pt.ul.fc.css.soccernow.repositories.JogoRepository;
import pt.ul.fc.css.soccernow.repositories.TitularRepository;

@Component
public class JogoHandler extends BaseHandler<Jogo, JogoDto> {

  private final JogoRepository jogoRepository;

  @Autowired private ArbitroRepository arbitroRepository;

  @Autowired private TitularRepository titularRepository;

  @Autowired private EstatisticasRepository estatisticasRepository;

  public JogoHandler(JogoRepository jogoRepository) {
    this.jogoRepository = jogoRepository;
  }

  @Override
  protected JogoRepository getRepository() {
    return jogoRepository;
  }

  @Override
  protected JogoDto toDto(Jogo jogo) {
    return JogoDto.fromEntity(jogo);
  }

  @Override
  protected Jogo toEntity(JogoDto dto) {
    Jogo jogo = new Jogo();

    jogo.setAmigavel(dto.isAmigavel());

    Arbitro arbitroPrincipal =
        arbitroRepository
            .findById(dto.getArbitroPrincipalId())
            .orElseThrow(() -> new IllegalArgumentException("Árbitro principal não encontrado"));

    Titular titularCasa =
        titularRepository
            .findById(dto.getTitularCasaId())
            .orElseThrow(() -> new IllegalArgumentException("Titular casa não encontrada"));

    Titular titularFora =
        titularRepository
            .findById(dto.getTitularForaId())
            .orElseThrow(() -> new IllegalArgumentException("Titular fora não encontrada"));

    Estatisticas estatisticas = new Estatisticas();
    jogo.setEstatisticas(estatisticas);

    jogo.setDate(dto.getDate());

    jogo.setArbitroPrincipal(arbitroPrincipal);

    jogo.setTitularCasa(titularCasa);
    jogo.setTitularFora(titularFora);

    List<Arbitro> arbitros =
        dto.getArbitrosIds().stream()
            .map(
                arbitroDto ->
                    arbitroRepository
                        .findById(arbitroDto)
                        .orElseThrow(
                            () -> new IllegalArgumentException("Árbitro auxiliar não encontrado")))
            .toList();
    jogo.setArbitros(arbitros);

    return jogo;
  }

  @Override
  public JogoDto add(JogoDto dto) {
    Jogo jogo = toEntity(dto);
    jogo = getRepository().save(jogo);
    return toDto(jogo);
  }

  @Override
  protected void updateEntityFields(Jogo jogo, JogoDto dto) {
    jogo.setDate(dto.getDate());

    jogo.setAmigavel(dto.isAmigavel());

    Arbitro arbitroPrincipal =
        arbitroRepository
            .findById(dto.getArbitroPrincipalId())
            .orElseThrow(() -> new IllegalArgumentException("Árbitro principal não encontrado"));
    jogo.setArbitroPrincipal(arbitroPrincipal);

    List<Arbitro> arbitros =
        dto.getArbitrosIds().stream()
            .map(
                arbitroDto ->
                    arbitroRepository
                        .findById(arbitroDto)
                        .orElseThrow(
                            () -> new IllegalArgumentException("Árbitro auxiliar não encontrado")))
            .collect(Collectors.toList());
    jogo.setArbitros(arbitros);

    Titular equipaCasa =
        titularRepository
            .findById(dto.getTitularCasaId())
            .orElseThrow(() -> new IllegalArgumentException("Titular Casa não encontrada"));
    Titular titularFora =
        titularRepository
            .findById(dto.getTitularForaId())
            .orElseThrow(() -> new IllegalArgumentException("Titular Fora não encontrada"));

    jogo.setTitularCasa(equipaCasa);
    jogo.setTitularFora(titularFora);
  }

  public List<JogoDto> getJogosRealizados() {
    List<Jogo> jogos = jogoRepository.findJogosRealizados();
    return jogos == null ? null : jogos.stream().map(JogoDto::fromEntity).toList();
  }

  public List<JogoDto> getJogosFuturos() {
  List<Jogo> jogos = jogoRepository.findJogosFuturos();
  return jogos == null ? null : jogos.stream().map(JogoDto::fromEntity).toList();
  }

  public List<JogoDto> getJogosByMinimoGolos(int minGolos) {
    List<Jogo> jogos = jogoRepository.findByTotalMinimoGolos(minGolos);
    return jogos == null ? null : jogos.stream().map(JogoDto::fromEntity).toList();
  }

  public List<JogoDto> getJogosByGolosBetween(int min, int max) {
    List<Jogo> jogos = jogoRepository.findByTotalGolosBetween(min, max);
    return jogos == null ? null : jogos.stream().map(JogoDto::fromEntity).toList();
  }

  public List<JogoDto> getJogosByLocalizacao(String local) {
    List<Jogo> jogos = jogoRepository.findByLocalizacaoContainingIgnoreCase(local);
    return jogos == null ? null : jogos.stream().map(JogoDto::fromEntity).toList();
  }

  public List<JogoDto> getJogosByTurno(int startHour, int endHour) {
    List<Jogo> jogos = jogoRepository.findByTurno(startHour, endHour);
    return jogos == null ? null : jogos.stream().map(JogoDto::fromEntity).toList();
  }
}
