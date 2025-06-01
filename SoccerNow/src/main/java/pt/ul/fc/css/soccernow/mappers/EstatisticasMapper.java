package pt.ul.fc.css.soccernow.mappers;

import pt.ul.fc.css.soccernow.dto.EstatisticasDto;
import pt.ul.fc.css.soccernow.entities.Estatisticas;

public class EstatisticasMapper {

  public static EstatisticasDto toDto(Estatisticas estatisticas) {
    EstatisticasDto dto = new EstatisticasDto();
    dto.setGolosCasa(estatisticas.getGolosCasa());
    dto.setGolosFora(estatisticas.getGolosFora());
    // needs more
    return dto;
  }

  public static Estatisticas toEntity(EstatisticasDto dto) {
    Estatisticas estatisticas = new Estatisticas();
    estatisticas.setId(dto.getId());
    // needs more

    return estatisticas;
  }
}
