package pt.ul.fc.css.soccernow.mappers;

import java.util.ArrayList;
import java.util.stream.Collectors;
import pt.ul.fc.css.soccernow.dto.EstatisticasDto;
import pt.ul.fc.css.soccernow.entities.Estatisticas;
import pt.ul.fc.css.soccernow.entities.Jogo;

public class EstatisticasMapper {

  public static EstatisticasDto toDto(Estatisticas estatisticas) {
    if (estatisticas == null) return null;

    EstatisticasDto dto = new EstatisticasDto();
    dto.setId(estatisticas.getId());
    dto.setJogoId(estatisticas.getJogo() != null ? estatisticas.getJogo().getId() : null);

    dto.setGolos(
        estatisticas.getGolos() != null
            ? estatisticas.getGolos().stream().map(GoloMapper::toDto).collect(Collectors.toList())
            : new ArrayList<>());

    dto.setCartoes(
        estatisticas.getCartoes() != null
            ? estatisticas.getCartoes().stream()
                .map(CartaoMapper::toDto)
                .collect(Collectors.toList())
            : new ArrayList<>());

    dto.setResultado(estatisticas.getResultado());
    dto.setGolosCasa(estatisticas.getGolosCasa());
    dto.setGolosFora(estatisticas.getGolosFora());

    return dto;
  }

  public static Estatisticas toEntity(EstatisticasDto dto, Jogo jogo) {
    if (dto == null) return null;

    Estatisticas estatisticas = new Estatisticas();
    estatisticas.setId(dto.getId());
    estatisticas.setJogo(jogo);
    estatisticas.setResultado(dto.getResultado());
    estatisticas.setGolosCasa(dto.getGolosCasa());
    estatisticas.setGolosFora(dto.getGolosFora());

    if (dto.getGolos() != null) {
      estatisticas.setGolos(
          dto.getGolos().stream()
              .map(goloDto -> GoloMapper.toEntity(goloDto, estatisticas))
              .collect(Collectors.toList()));
    } else {
      estatisticas.setGolos(new ArrayList<>());
    }

    if (dto.getCartoes() != null) {
      estatisticas.setCartoes(
          dto.getCartoes().stream()
              .map(cartaoDto -> CartaoMapper.toEntity(cartaoDto, estatisticas))
              .collect(Collectors.toList()));
    } else {
      estatisticas.setCartoes(new ArrayList<>());
    }

    return estatisticas;
  }
}
