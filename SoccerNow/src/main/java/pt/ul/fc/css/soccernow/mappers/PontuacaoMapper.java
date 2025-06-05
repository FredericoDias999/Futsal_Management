package pt.ul.fc.css.soccernow.mappers;

import pt.ul.fc.css.soccernow.dto.PontuacaoDto;
import pt.ul.fc.css.soccernow.entities.Pontuacao;

public class PontuacaoMapper {

  public static PontuacaoDto toDto(Pontuacao entity) {
    if (entity == null) return null;

    PontuacaoDto dto = new PontuacaoDto();
    dto.setEquipaId(entity.getEquipaId());
    dto.setPontos(entity.getPontos());

    return dto;
  }

  public static Pontuacao toEntity(PontuacaoDto dto) {
    if (dto == null) return null;

    Pontuacao entity = new Pontuacao();
    entity.setEquipaId(dto.getEquipaId());
    entity.setPontos(dto.getPontos());

    return entity;
  }
}
