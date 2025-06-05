package pt.ul.fc.css.soccernow.mappers;

import java.util.List;
import java.util.stream.Collectors;
import pt.ul.fc.css.soccernow.dto.CampeonatoPontosDto;
import pt.ul.fc.css.soccernow.dto.PontuacaoDto;
import pt.ul.fc.css.soccernow.entities.CampeonatoPontos;
import pt.ul.fc.css.soccernow.entities.Conquista;
import pt.ul.fc.css.soccernow.entities.Jogo;
import pt.ul.fc.css.soccernow.entities.Pontuacao;

public class CampeonatoPontosMapper {

  public static CampeonatoPontosDto toDto(CampeonatoPontos entity) {
    if (entity == null) return null;

    CampeonatoPontosDto dto = new CampeonatoPontosDto();
    dto.setId(entity.getId());
    dto.setNome(entity.getNome());

    // Extract IDs
    if (entity.getJogos() != null) {
      dto.setJogosIds(entity.getJogos().stream().map(Jogo::getId).collect(Collectors.toList()));
    }

    if (entity.getConquistas() != null) {
      dto.setConquistasIds(
          entity.getConquistas().stream().map(Conquista::getId).collect(Collectors.toList()));
    }

    // If Campeonato has associated Equipas, add their IDs
    if (entity.getJogos() != null) {
      dto.setEquipasIds(
          entity.getJogos().stream()
              .flatMap(j -> List.of(j.getTitularCasa(), j.getTitularFora()).stream())
              .map(t -> t.getEquipa().getId())
              .distinct()
              .collect(Collectors.toList()));
    }

    if (entity.getPontuacoes() != null) {
      List<PontuacaoDto> pontuacaoDtos =
          entity.getPontuacoes().stream().map(PontuacaoMapper::toDto).collect(Collectors.toList());
      dto.setPontuacoes(pontuacaoDtos);
    }

    return dto;
  }

  public static CampeonatoPontos toEntity(CampeonatoPontosDto dto) {
    if (dto == null) return null;

    CampeonatoPontos entity = new CampeonatoPontos();
    entity.setId(dto.getId());
    entity.setNome(dto.getNome());

    // jogos, conquistas and equipas are ID-only in the DTO, handled in the service
    // Pontuacoes can be mapped
    if (dto.getPontuacoes() != null) {
      List<Pontuacao> pontuacoes =
          dto.getPontuacoes().stream().map(PontuacaoMapper::toEntity).collect(Collectors.toList());
      entity.setPontuacoes(pontuacoes);
    }

    return entity;
  }
}
