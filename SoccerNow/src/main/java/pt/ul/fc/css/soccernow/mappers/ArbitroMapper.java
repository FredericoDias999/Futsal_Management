package pt.ul.fc.css.soccernow.mappers;

import pt.ul.fc.css.soccernow.dto.ArbitroDto;
import pt.ul.fc.css.soccernow.entities.Arbitro;

public class ArbitroMapper {

  public static ArbitroDto toDto(Arbitro arbitro) {
    ArbitroDto dto = new ArbitroDto();
    dto.setId(arbitro.getId());
    dto.setNome(arbitro.getNome());
    dto.setCertificado(arbitro.isCertificado());
    return dto;
  }

  public static Arbitro toEntity(ArbitroDto dto) {
    Arbitro arbitro = new Arbitro();
    arbitro.setId(dto.getId());
    arbitro.setNome(dto.getNome());
    arbitro.setCertificado(dto.isCertificado());
    return arbitro;
  }
}
