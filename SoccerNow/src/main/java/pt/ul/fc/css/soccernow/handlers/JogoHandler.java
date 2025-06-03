package pt.ul.fc.css.soccernow.handlers;

import jakarta.persistence.EntityNotFoundException;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.webjars.NotFoundException;
import pt.ul.fc.css.soccernow.dto.*;
import pt.ul.fc.css.soccernow.entities.*;
import pt.ul.fc.css.soccernow.exceptions.JogoInUseException;
import pt.ul.fc.css.soccernow.mappers.JogoMapper;
import pt.ul.fc.css.soccernow.repositories.*;

@Component
public class JogoHandler extends BaseHandler<Jogo, JogoDto> {

  private final JogoRepository jogoRepository;

  @Autowired private CampeonatoPontosRepository campeonatoPontosRepository;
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
    return JogoMapper.toDto(jogo);
  }

  @Override
  protected Jogo toEntity(JogoDto dto) {

    Titular titularCasa =
        titularRepository
            .findById(dto.getTitularCasa().getId())
            .orElseThrow(() -> new NotFoundException("Titular casa not found"));

    Titular titularFora =
        titularRepository
            .findById(dto.getTitularFora().getId())
            .orElseThrow(() -> new NotFoundException("Titular fora not found"));

    return JogoMapper.toEntity(dto, titularCasa, titularFora);

    /*Jogo jogo;

    if (dto.getId() != null) {
      jogo = jogoRepository.findById(dto.getId()).orElse(new Jogo());
    } else {
      jogo = new Jogo();

      Estatisticas novaEstatisticas = new Estatisticas();
      estatisticasRepository.save(novaEstatisticas);
      jogo.setEstatisticas(novaEstatisticas);
    }

    if (dto.getEstatisticas() != null && jogo.getEstatisticas() == null) {
      Estatisticas estatisticas = EstatisticasMapper.toEntity(dto.getEstatisticas());

      jogo.setEstatisticas(estatisticas);
    }

    jogo.setAmigavel(dto.isAmigavel());
    jogo.setDate(dto.getDate());
    jogo.setCampo(dto.getCampo());
    jogo.setTurno(dto.getTurno());

    Arbitro arbitroPrincipal =
        arbitroRepository
            .findById(dto.getArbitroPrincipalId())
            .orElseThrow(() -> new IllegalArgumentException("Árbitro principal não encontrado"));
    jogo.setArbitroPrincipal(arbitroPrincipal);

    Titular titularCasa =
        titularRepository
            .findById(dto.getTitularCasaId())
            .orElseThrow(() -> new IllegalArgumentException("Titular casa não encontrada"));
    jogo.setTitularCasa(titularCasa);

    Titular titularFora =
        titularRepository
            .findById(dto.getTitularForaId())
            .orElseThrow(() -> new IllegalArgumentException("Titular fora não encontrada"));
    jogo.setTitularFora(titularFora);

    List<Arbitro> arbitros =
        dto.getArbitrosIds().stream()
            .map(
                id ->
                    arbitroRepository
                        .findById(id)
                        .orElseThrow(
                            () -> new IllegalArgumentException("Árbitro auxiliar não encontrado")))
            .toList();
    jogo.setArbitros(arbitros);

    return jogo;*/
  }

  @Override
  public JogoDto add(JogoDto dto) {
    Titular titularCasa =
        titularRepository
            .findById(dto.getTitularCasa().getId())
            .orElseThrow(() -> new NotFoundException("Titular casa not found"));

    Titular titularFora =
        titularRepository
            .findById(dto.getTitularFora().getId())
            .orElseThrow(() -> new NotFoundException("Titular fora not found"));

    // Check if same titular on both sides
    if (titularCasa.getId().equals(titularFora.getId())) {
      throw new IllegalArgumentException("Titular casa and titular fora must be different.");
    }

    // Check if jogo already exists on same date + turno + campo
    boolean conflictExists =
        jogoRepository.existsByDateAndCampoAndTurno(dto.getDate(), dto.getCampo(), dto.getTurno());
    if (conflictExists) {
      throw new IllegalArgumentException(
          "Another jogo already exists on this date, campo, and turno.");
    }

    // Build entity and save
    Jogo jogo = JogoMapper.toEntity(dto, titularCasa, titularFora);
    jogo = jogoRepository.save(jogo);
    return toDto(jogo);
  }

  @Override
  protected void updateEntityFields(Jogo jogo, JogoDto dto) {

    if (dto.getDate() != null) jogo.setDate(dto.getDate());

    jogo.setAmigavel(dto.isAmigavel());

    Arbitro arbitroPrincipal =
        arbitroRepository
            .findById(dto.getArbitroPrincipal().getId())
            .orElseThrow(() -> new IllegalArgumentException("Árbitro principal não encontrado"));
    jogo.setArbitroPrincipal(arbitroPrincipal);

    List<Arbitro> arbitros =
        dto.getArbitros().stream()
            .map(
                arbitroDto ->
                    arbitroRepository
                        .findById(arbitroDto.getId())
                        .orElseThrow(
                            () -> new IllegalArgumentException("Árbitro auxiliar não encontrado")))
            .collect(Collectors.toList());
    jogo.setArbitros(arbitros);

    Titular equipaCasa =
        titularRepository
            .findById(dto.getTitularCasa().getId())
            .orElseThrow(() -> new IllegalArgumentException("Titular Casa não encontrada"));
    Titular titularFora =
        titularRepository
            .findById(dto.getTitularFora().getId())
            .orElseThrow(() -> new IllegalArgumentException("Titular Fora não encontrada"));

    Estatisticas estatisticas =
        estatisticasRepository
            .findById(dto.getEstatisticas().getId())
            .orElseThrow(() -> new IllegalArgumentException("Estatisticas Fora não encontrada"));

    jogo.setEstatisticas(estatisticas);
    jogo.setTitularCasa(equipaCasa);
    jogo.setTitularFora(titularFora);
  }

  @Override
  public boolean delete(Long id) {
    Optional<Jogo> jogoOpt = jogoRepository.findById(id);
    if (jogoOpt.isEmpty()) {
      throw new EntityNotFoundException("Jogo not found");
    }

    Jogo jogo = jogoOpt.get();

    boolean isInUse =
        campeonatoPontosRepository.findAll().stream()
            .anyMatch(c -> c.getJogos().stream().anyMatch(j -> j.getId().equals(id)));

    if (isInUse) {
      throw new JogoInUseException("Cannot delete Jogo because it is used in a Campeonato");
    }

    jogoRepository.delete(jogo);
    return true;
  }

  // Filters

  public List<JogoDto> filtrarJogosRealizados() {
    List<Jogo> jogos = jogoRepository.findByConcluidoTrue();

    return jogos == null ? Collections.emptyList() : jogos.stream().map(JogoMapper::toDto).toList();
  }

  public List<JogoDto> filtrarJogosPorRealizar() {
    List<Jogo> jogos = jogoRepository.findByConcluidoFalse();

    return jogos == null ? Collections.emptyList() : jogos.stream().map(JogoMapper::toDto).toList();
  }

  public List<JogoDto> filtrarPorNumGolos(int numGolos) {
    List<Jogo> jogos = jogoRepository.findByTotalGolos(numGolos);

    return jogos == null ? Collections.emptyList() : jogos.stream().map(JogoMapper::toDto).toList();
  }

  public List<JogoDto> filtrarPorCampo(Campo campo) {
    List<Jogo> jogos = jogoRepository.findByCampo(campo);

    return jogos == null ? Collections.emptyList() : jogos.stream().map(JogoMapper::toDto).toList();
  }

  public List<JogoDto> filtrarPorTurno(Turno turno) {
    List<Jogo> jogos = jogoRepository.findByTurno(turno);

    return jogos == null ? Collections.emptyList() : jogos.stream().map(JogoMapper::toDto).toList();
  }
}
