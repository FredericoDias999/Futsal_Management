package pt.ul.fc.css.soccernow.mappers;

import java.util.stream.Collectors;
import pt.ul.fc.css.soccernow.dto.TitularDto;
import pt.ul.fc.css.soccernow.entities.Equipa;
import pt.ul.fc.css.soccernow.entities.Titular;

public class TitularMapper {

  public static TitularDto toDto(Titular titular) {
    if (titular == null) return null;

    TitularDto dto = new TitularDto();

    if (titular.getId() != null) {
      dto.setId(titular.getId());
    }

    if (titular.getNome() != null) {
      dto.setNome(titular.getNome());
    }

    if (titular.getJogadores() != null) {
      dto.setJogadores(
          titular.getJogadores().stream().map(JogadorMapper::toDto).collect(Collectors.toList()));
    }

    if (titular.getEquipa() != null) {
      // Using ID to avoid circular loop during conversion Dto<->Entity
      dto.setEquipaId(titular.getEquipa().getId());
    }

    if (titular.getGk() != null) {
      dto.setGk(JogadorMapper.toDto(titular.getGk()));
    }

    return dto;
  }

  public static Titular toEntity(TitularDto dto, Equipa equipa) {
    if (dto == null) return null;

    Titular titular = new Titular();

    if (dto.getId() != null) {
      titular.setId(dto.getId());
    }

    if (dto.getNome() != null) {
      titular.setNome(dto.getNome());
    }

    if (dto.getJogadores() != null) {
      titular.setJogadores(
          dto.getJogadores().stream().map(JogadorMapper::toEntity).collect(Collectors.toList()));
    }

    if (equipa != null) {
      titular.setEquipa(equipa);
    }

    if (dto.getGk() != null) {
      titular.setGk(JogadorMapper.toEntity(dto.getGk()));
    }

    return titular;
  }
}
