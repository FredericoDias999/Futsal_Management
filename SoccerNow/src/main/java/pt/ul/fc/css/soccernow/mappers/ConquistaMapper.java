package pt.ul.fc.css.soccernow.mappers;

import pt.ul.fc.css.soccernow.dto.ConquistaDto;
import pt.ul.fc.css.soccernow.entities.Campeonato;
import pt.ul.fc.css.soccernow.entities.Conquista;
import pt.ul.fc.css.soccernow.entities.Equipa;

public class ConquistaMapper {

  public static ConquistaDto toDto(Conquista conquista) {
    if (conquista == null) return null;

    ConquistaDto dto = new ConquistaDto();
    dto.setId(conquista.getId());
    dto.setPosicao(conquista.getPosicao());

    if (conquista.getCampeonato() != null) {
      dto.setCampeonatoId(conquista.getCampeonato().getId());
    }

    if (conquista.getEquipa() != null) {
      dto.setEquipaId(conquista.getEquipa().getId());
    }

    return dto;
  }

  public static Conquista toEntity(ConquistaDto dto, Campeonato campeonato, Equipa equipa) {
    if (dto == null) return null;

    Conquista conquista = new Conquista();
    conquista.setId(dto.getId());
    conquista.setPosicao(dto.getPosicao());
    conquista.setCampeonato(campeonato);
    conquista.setEquipa(equipa);

    return conquista;
  }
}
