package pt.ul.fc.css.soccernow.mappers;

import pt.ul.fc.css.soccernow.dto.JogadorDto;
import pt.ul.fc.css.soccernow.entities.Jogador;

public class JogadorMapper {

  public static JogadorDto toDto(Jogador jogador) {
    JogadorDto dto = new JogadorDto();

    if (jogador.getId() != null) {
      dto.setId(jogador.getId());
    }
    if (jogador.getNome() != null) {
      dto.setNome(jogador.getNome());
    }

    dto.setPosition(jogador.getPosition());

    return dto;
  }

  public static Jogador toEntity(JogadorDto dto) {
    Jogador jogador = new Jogador();

    if (dto.getId() != null) {
      jogador.setId(dto.getId());
    }

    if (dto.getNome() != null) {
      jogador.setNome(dto.getNome());
    }

    jogador.setPosition(dto.getPosition());

    return jogador;
  }
}
