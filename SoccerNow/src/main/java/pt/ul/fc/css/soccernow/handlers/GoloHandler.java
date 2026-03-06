package pt.ul.fc.css.soccernow.handlers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pt.ul.fc.css.soccernow.dto.GoloDto;
import pt.ul.fc.css.soccernow.entities.Estatisticas;
import pt.ul.fc.css.soccernow.entities.Golo;
import pt.ul.fc.css.soccernow.entities.Jogador;
import pt.ul.fc.css.soccernow.repositories.EstatisticasRepository;
import pt.ul.fc.css.soccernow.repositories.GoloRepository;
import pt.ul.fc.css.soccernow.repositories.JogadorRepository;

@Service
public class GoloHandler extends BaseHandler<Golo, GoloDto> {

  @Autowired private GoloRepository goloRepository;

  @Autowired private JogadorRepository jogadorRepository;

  @Autowired private EstatisticasRepository estatisticasRepository;

  @Override
  protected GoloRepository getRepository() {
    return goloRepository;
  }

  @Override
  protected GoloDto toDto(Golo golo) {
    return GoloDto.fromEntity(golo);
  }

  @Override
  protected Golo toEntity(GoloDto dto) {
    Jogador jogador =
        jogadorRepository
            .findById(dto.getJogadorId())
            .orElseThrow(
                () ->
                    new IllegalArgumentException(
                        "Jogador com ID " + dto.getJogadorId() + " não encontrado."));
    Estatisticas estatisticas =
        estatisticasRepository
            .findById(dto.getEstatisticasId())
            .orElseThrow(
                () ->
                    new IllegalArgumentException(
                        "Estatisticas com ID " + dto.getEstatisticasId() + " não encontrado."));

    Golo golo = new Golo();
    golo.setId(dto.getId());
    golo.setMinuteScored(dto.getMinuteScored());
    golo.setJogador(jogador);
    golo.setEstatisticas(estatisticas);

    return golo;
  }

  @Override
  protected void updateEntityFields(Golo golo, GoloDto dto) {
    golo.setMinuteScored(dto.getMinuteScored());
    Jogador jogador =
        jogadorRepository
            .findById(dto.getJogadorId())
            .orElseThrow(
                () ->
                    new IllegalArgumentException(
                        "Jogador com ID " + dto.getJogadorId() + " não encontrado."));
    golo.setJogador(jogador);
    Estatisticas estatisticas =
        estatisticasRepository
            .findById(dto.getEstatisticasId())
            .orElseThrow(
                () ->
                    new IllegalArgumentException(
                        "Estatisticas com ID " + dto.getEstatisticasId() + " não encontrado."));
    golo.setEstatisticas(estatisticas);
  }
}
