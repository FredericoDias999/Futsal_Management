package pt.ul.fc.css.soccernow.handlers;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import pt.ul.fc.css.soccernow.dto.CampeonatoPontosDto;
import pt.ul.fc.css.soccernow.dto.JogoDto;
import pt.ul.fc.css.soccernow.dto.PontuacaoDto;
import pt.ul.fc.css.soccernow.entities.*;
import pt.ul.fc.css.soccernow.mappers.*;
import pt.ul.fc.css.soccernow.repositories.CampeonatoPontosRepository;
import pt.ul.fc.css.soccernow.repositories.EquipaRepository;
import pt.ul.fc.css.soccernow.repositories.JogoRepository;

@Component
public class CampeonatoPontosHandler extends BaseHandler<CampeonatoPontos, CampeonatoPontosDto> {

    private final CampeonatoPontosRepository campeonatoPontosRepository;

    @Autowired private EquipaRepository equipaRepository;

    @Autowired private JogoRepository jogoRepository;

    public CampeonatoPontosHandler(CampeonatoPontosRepository campeonatoPontosRepository) {
        this.campeonatoPontosRepository = campeonatoPontosRepository;
    }

    @Override
    protected CampeonatoPontosRepository getRepository() {
        return campeonatoPontosRepository;
    }

    @Override
    protected CampeonatoPontosDto toDto(CampeonatoPontos campeonato) {
        return CampeonatoPontosDto.fromEntity(campeonato);
    }

    @Override
    protected CampeonatoPontos toEntity(CampeonatoPontosDto dto) {
        CampeonatoPontos campeonato = new CampeonatoPontos();

    campeonato.setNome(dto.getNome());
    List<Equipa> equipas =
        dto.getEquipasIds().stream()
            .map(
                id ->
                    equipaRepository
                        .findById(id)
                        .orElseThrow(
                            () ->
                                new IllegalArgumentException(
                                    "Equipa com ID " + id + " não encontrada")))
            .toList();

    if (equipas.size() < 8) {
      throw new IllegalArgumentException("Campeonato deve ter pelo menos 8 equipas.");
    }

    campeonato.setEquipas(equipas);

        List<Jogo> jogos =
            dto.getJogosIds().stream()
                .map(
                    id ->
                        jogoRepository
                            .findById(id)
                            .orElseThrow(
                                () ->
                                    new IllegalArgumentException(
                                        "Jogo com ID " + id + " não encontrado")))
                .toList();
        campeonato.setJogos(jogos);

        List<Pontuacao> pontuacoes = new ArrayList<>();
        for (PontuacaoDto pDto : dto.getPontuacoes()) {
        Equipa equipa =
            equipaRepository
                .findById(pDto.getEquipaId())
                .orElseThrow(
                    () ->
                        new IllegalArgumentException(
                            "Equipa com ID " + pDto.getEquipaId() + " não encontrada"));

        Pontuacao p = new Pontuacao();
        p.setEquipaId(equipa.getId());
        p.setPontos(pDto.getPontos());
        pontuacoes.add(p);
        }
        campeonato.setPontuacoes(pontuacoes);

        return campeonato;
    }

    @Override
    protected void updateEntityFields(CampeonatoPontos campeonato, CampeonatoPontosDto dto) {
        List<Equipa> equipas =
            dto.getEquipasIds().stream()
                .map(
                    id ->
                        equipaRepository
                            .findById(id)
                            .orElseThrow(
                                () ->
                                    new IllegalArgumentException(
                                        "Equipa com ID " + id + " não encontrada")))
                .collect(Collectors.toCollection(ArrayList::new));
        campeonato.setEquipas(equipas);

        List<Jogo> jogos =
            dto.getJogosIds().stream()
                .map(
                    id ->
                        jogoRepository
                            .findById(id)
                            .orElseThrow(
                                () ->
                                    new IllegalArgumentException(
                                        "Jogo com ID " + id + " não encontrado")))
                .collect(Collectors.toCollection(ArrayList::new));
        campeonato.setJogos(jogos);

        List<Pontuacao> pontuacoes = new ArrayList<>();
        for (PontuacaoDto pDto : dto.getPontuacoes()) {
        Equipa equipa =
            equipaRepository
                .findById(pDto.getEquipaId())
                .orElseThrow(
                    () ->
                        new IllegalArgumentException(
                            "Equipa com ID " + pDto.getEquipaId() + " não encontrada"));

      Pontuacao p = new Pontuacao();
      p.setEquipaId(equipa.getId());
      p.setPontos(pDto.getPontos());
      pontuacoes.add(p);
    }
    campeonato.setPontuacoes(pontuacoes);
  }

  public CampeonatoPontosDto addJogo(Long campeonatoId, JogoDto jogoDto) {
    CampeonatoPontos campeonato =
        campeonatoPontosRepository
            .findById(campeonatoId)
            .orElseThrow(
                () ->
                    new IllegalArgumentException(
                        "Campeonato não encontrado com id: " + campeonatoId));

    // Fetch Equipa for TitularCasa
    Long equipaCasaId = jogoDto.getTitularCasa().getEquipaId();
    Long equipaForaId = jogoDto.getTitularFora().getEquipaId();

    Equipa equipaCasa =
        equipaRepository
            .findById(equipaCasaId)
            .orElseThrow(
                () ->
                    new IllegalArgumentException(
                        "Equipa casa não encontrada com id: " + equipaCasaId));

    Equipa equipaFora =
        equipaRepository
            .findById(equipaForaId)
            .orElseThrow(
                () ->
                    new IllegalArgumentException(
                        "Equipa fora não encontrada com id: " + equipaForaId));

    // Build Titulars with their associated Equipa
    Titular titularCasa = TitularMapper.toEntity(jogoDto.getTitularCasa(), equipaCasa);
    Titular titularFora = TitularMapper.toEntity(jogoDto.getTitularFora(), equipaFora);

    // Convert and add Jogo
    Jogo jogo = JogoMapper.toEntity(jogoDto, titularCasa, titularFora);

    boolean added = campeonato.addJogo(jogo);

    if (!added) {
      throw new IllegalStateException(
          "Jogo inválido: é necessário pelo menos um árbitro certificado.");
    }

    campeonato = campeonatoPontosRepository.save(campeonato);
    return CampeonatoPontosMapper.toDto(campeonato);
  }

  public boolean removeJogo(Long campeonatoId, Long jogoId) {
    CampeonatoPontos campeonato =
        campeonatoPontosRepository
            .findById(campeonatoId)
            .orElseThrow(
                () ->
                    new IllegalArgumentException(
                        "Campeonato não encontrado com id: " + campeonatoId));

    Jogo jogo =
        jogoRepository
            .findById(jogoId)
            .orElseThrow(
                () -> new IllegalArgumentException("Jogo não encontrado com id: " + jogoId));

    if (!campeonato.getJogos().contains(jogo)) {
      throw new IllegalArgumentException(
          "Jogo com Id " + jogoId + " não pertence ao Campeonato com id: " + campeonatoId);
    }

    if (jogo.isConcluido()) {
      throw new IllegalArgumentException("Jogo concluido, não pode ser cancelado");
    }

    if (jogo.getEstatisticas() != null) {
      boolean jogoIniciado =
          (jogo.getEstatisticas().getGolosCasa() > 0
              || jogo.getEstatisticas().getGolosFora() > 0
              || !jogo.getEstatisticas().getGolos().isEmpty()
              || !jogo.getEstatisticas().getCartoes().isEmpty());

      if (jogoIniciado) {
        throw new IllegalArgumentException("Jogo já começou e não pode ser cancelado.");
      }
    }
    return true;
  }

  public List<JogoDto> getJogos(Long campeonatoId) {
    CampeonatoPontos campeonato =
        campeonatoPontosRepository
            .findById(campeonatoId)
            .orElseThrow(
                () ->
                    new IllegalArgumentException(
                        "Campeonato não encontrado com id: " + campeonatoId));

    List<Jogo> jogos = campeonato.getJogos();

    return jogos.stream().map(JogoMapper::toDto).collect(Collectors.toList());
  }

  // Filters

  public List<CampeonatoPontosDto> filtrarPorNome(String nome) {
    List<CampeonatoPontos> campeonatos =
        campeonatoPontosRepository.findByNomeContainingIgnoreCase(nome);
    return campeonatos == null
        ? null
        : campeonatos.stream().map(CampeonatoPontosDto::fromEntity).toList();
  }

  public List<CampeonatoPontosDto> filtrarPorEquipa(String equipaNome) {
    List<CampeonatoPontos> campeonatos = campeonatoPontosRepository.findByEquipa(equipaNome);
    return campeonatos == null
        ? null
        : campeonatos.stream().map(CampeonatoPontosDto::fromEntity).toList();
  }

  public List<CampeonatoPontosDto> filtrarPorNumJogosRealizados(long num) {
    List<CampeonatoPontos> campeonatos = campeonatoPontosRepository.findByNumJogosRealizados(num);
    return campeonatos == null
        ? null
        : campeonatos.stream().map(CampeonatoPontosDto::fromEntity).toList();
  }

  public List<CampeonatoPontosDto> filtrarPorNumJogosPorRealizar(long num) {
    List<CampeonatoPontos> campeonatos = campeonatoPontosRepository.findByNumJogosPorRealizar(num);
    return campeonatos == null
        ? null
        : campeonatos.stream().map(CampeonatoPontosDto::fromEntity).toList();
  }
}
