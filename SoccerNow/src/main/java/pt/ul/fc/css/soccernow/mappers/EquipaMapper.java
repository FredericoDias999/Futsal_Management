package pt.ul.fc.css.soccernow.mappers;

import java.util.List;
import java.util.stream.Collectors;
import pt.ul.fc.css.soccernow.dto.EquipaDto;
import pt.ul.fc.css.soccernow.entities.Conquista;
import pt.ul.fc.css.soccernow.entities.Equipa;

public class EquipaMapper {

  public static EquipaDto toDto(Equipa equipa) {
    if (equipa == null) return null;

    EquipaDto dto = new EquipaDto();

    if (equipa.getId() != null) {
      dto.setId(equipa.getId());
    }
    dto.setNome(equipa.getNome());

    if (equipa.getJogadores() != null) {
      dto.setJogadores(
          equipa.getJogadores().stream().map(JogadorMapper::toDto).collect(Collectors.toList()));
    }

    if (equipa.getEquipaInicial() != null) {
      dto.setEquipaInicial(TitularMapper.toDto(equipa.getEquipaInicial()));
    }

    if (equipa.getHistoricoJogos() != null) {
      dto.setHistoricoJogos(
          equipa.getHistoricoJogos().stream().map(JogoMapper::toDto).collect(Collectors.toList()));
    }

    if (equipa.getConquistas() != null) {
      dto.setConquistas(
          equipa.getConquistas().stream().map(ConquistaMapper::toDto).collect(Collectors.toList()));
    }

    return dto;
  }

  public static Equipa toEntity(EquipaDto dto, List<Conquista> conquistas) {
    if (dto == null) return null;

    Equipa equipa = new Equipa();

    if (dto.getId() != null) {
      equipa.setId(dto.getId());
    }

    equipa.setNome(dto.getNome());

    if (dto.getJogadores() != null) {
      equipa.setJogadores(
          dto.getJogadores().stream().map(JogadorMapper::toEntity).collect(Collectors.toList()));
    }

    /*if (dto.getHistoricoJogos() != null) {
      equipa.setHistoricoJogos(
          dto.getHistoricoJogos().stream().map(JogoMapper::toEntity).collect(Collectors.toList()));
    }*/

    if (conquistas != null) {
      equipa.setConquistas(conquistas);
    }

    return equipa;
  }
}
