package pt.ul.fc.css.soccernow.mappers;

import pt.ul.fc.css.soccernow.dto.GoloDto;
import pt.ul.fc.css.soccernow.entities.Estatisticas;
import pt.ul.fc.css.soccernow.entities.Golo;
import pt.ul.fc.css.soccernow.entities.Jogador;

public class GoloMapper {

  public static GoloDto toDto(Golo golo) {
    if (golo == null) return null;

    GoloDto dto = new GoloDto();
    dto.setId(golo.getId());
    dto.setMinuteScored(golo.getMinuteScored());
    dto.setJogadorId(golo.getJogador() != null ? golo.getJogador().getId() : null);
    dto.setEstatisticasId(golo.getEstatisticas() != null ? golo.getEstatisticas().getId() : null);

    return dto;
  }

  public static Golo toEntity(GoloDto dto, Estatisticas estatisticas) {
    if (dto == null) return null;

    Golo golo = new Golo();
    golo.setId(dto.getId());
    golo.setMinuteScored(dto.getMinuteScored());

    if (dto.getJogadorId() != null) {
      Jogador jogador = new Jogador();
      jogador.setId(dto.getJogadorId());
      golo.setJogador(jogador);
    }

    golo.setEstatisticas(estatisticas);

    return golo;
  }
}
