package pt.ul.fc.css.soccernow.mappers;

import java.util.stream.Collectors;
import pt.ul.fc.css.soccernow.dto.JogoDto;
import pt.ul.fc.css.soccernow.entities.Estatisticas;
import pt.ul.fc.css.soccernow.entities.Jogo;
import pt.ul.fc.css.soccernow.entities.Titular;

public class JogoMapper {

  public static JogoDto toDto(Jogo jogo) {
    if (jogo == null) return null;

    JogoDto dto = new JogoDto();

    dto.setId(jogo.getId());
    dto.setDate(jogo.getDate());
    dto.setAmigavel(jogo.isAmigavel());
    dto.setTurno(jogo.getTurno());
    dto.setCampo(jogo.getCampo());
    dto.setConcluido(jogo.isConcluido());

    // These are not bidirectional – use DTOs or partial info
    if (jogo.getTitularCasa() != null) {
      dto.setTitularCasa(TitularMapper.toDto(jogo.getTitularCasa()));
    }

    if (jogo.getTitularFora() != null) {
      dto.setTitularFora(TitularMapper.toDto(jogo.getTitularFora()));
    }

    if (jogo.getArbitroPrincipal() != null) {
      dto.setArbitroPrincipal(ArbitroMapper.toDto(jogo.getArbitroPrincipal()));
    }

    if (jogo.getArbitros() != null) {
      dto.setArbitros(
          jogo.getArbitros().stream().map(ArbitroMapper::toDto).collect(Collectors.toList()));
    }

    if (jogo.getEstatisticas() != null) {
      dto.setEstatisticas(EstatisticasMapper.toDto(jogo.getEstatisticas()));
    }

    return dto;
  }

  public static Jogo toEntity(JogoDto dto, Titular titularCasa, Titular titularFora) {
    if (dto == null) return null;

    Jogo jogo = new Jogo();

    if (dto.getId() != null) {
      jogo.setId(dto.getId());
    }

    jogo.setDate(dto.getDate());
    jogo.setAmigavel(dto.isAmigavel());
    jogo.setTurno(dto.getTurno());
    jogo.setCampo(dto.getCampo());
    jogo.setConcluido(dto.isConcluido());

    jogo.setTitularCasa(titularCasa);
    jogo.setTitularFora(titularFora);

    jogo.setArbitroPrincipal(ArbitroMapper.toEntity(dto.getArbitroPrincipal()));
    jogo.setArbitros(
        dto.getArbitros().stream().map(ArbitroMapper::toEntity).collect(Collectors.toList()));

    if (dto.getEstatisticas() != null) {
      Estatisticas estatisticas = EstatisticasMapper.toEntity(dto.getEstatisticas(), jogo);
      jogo.setEstatisticas(estatisticas);
    }

    return jogo;
  }
}
