package pt.ul.fc.css.soccernow.handlers;

import jakarta.persistence.EntityNotFoundException;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pt.ul.fc.css.soccernow.dto.EstatisticasDto;
import pt.ul.fc.css.soccernow.dto.GoloDto;
import pt.ul.fc.css.soccernow.dto.JogadorDto;
import pt.ul.fc.css.soccernow.entities.Estatisticas;
import pt.ul.fc.css.soccernow.entities.Golo;
import pt.ul.fc.css.soccernow.entities.Jogador;
import pt.ul.fc.css.soccernow.repositories.EstatisticasRepository;
import pt.ul.fc.css.soccernow.repositories.GoloRepository;
import pt.ul.fc.css.soccernow.repositories.JogadorRepository;

@Service
public class GoloHandler {

  @Autowired private GoloRepository goloRepository;

  @Autowired private JogadorRepository jogadorRepository;

  @Autowired private EstatisticasRepository estatisticasRepository;

  @Autowired private Utilizador_Handler utilizadorHandler;

  // Criar um novo golo
  public GoloDto criarGolo(GoloDto dto) {
    Golo golo = toEntity(dto);
    Golo salvo = goloRepository.save(golo);
    return toDto(salvo);
  }

  // Atualizar um golo existente
  public GoloDto atualizarGolo(Long id, GoloDto dto) {
    Optional<Golo> optionalGolo = goloRepository.findById(id);
    if (optionalGolo.isEmpty()) {
      throw new EntityNotFoundException("Golo com ID " + id + " não encontrado.");
    }

    Golo golo = optionalGolo.get();

    Jogador jogador =
        jogadorRepository
            .findById(dto.getJogador().getPkId())
            .orElseThrow(
                () ->
                    new EntityNotFoundException(
                        "Jogador com ID " + dto.getJogador().getPkId() + " não encontrado."));

    Estatisticas estatisticas =
        estatisticasRepository
            .findById(dto.getEstatisticas().getPkId())
            .orElseThrow(
                () ->
                    new EntityNotFoundException(
                        "Estatísticas com ID "
                            + dto.getEstatisticas().getPkId()
                            + " não encontradas."));

    golo.setMinuteScored(dto.getMinuteScored());
    golo.setJogador(jogador);
    golo.setEstatisticas(estatisticas);

    Golo atualizado = goloRepository.save(golo);
    return toDto(atualizado);
  }

  // Remover golo
  public void removerGolo(Long id) {
    goloRepository.deleteById(id);
  }

  // Procurar golo por ID
  public GoloDto procurarGolo(Long id) {
    return goloRepository.findById(id).map(this::toDto).orElse(null);
  }

  // Conversão entidade → DTO
  public GoloDto toDto(Golo golo) {
    if (golo == null) return null;

    GoloDto dto = new GoloDto();
    dto.setPkId(golo.getPkId());
    dto.setMinuteScored(golo.getMinuteScored());

    JogadorDto jogadorDto = utilizadorHandler.mapToDtoP(golo.getJogador());
    EstatisticasDto estatisticasDto = new EstatisticasDto();
    estatisticasDto.setPkId(golo.getEstatisticas().getId());

    dto.setJogador(jogadorDto);
    dto.setEstatisticas(estatisticasDto);

    return dto;
  }

  // Conversão DTO → entidade
  public Golo toEntity(GoloDto dto) {
    if (dto == null) return null;

    Jogador jogador =
        jogadorRepository
            .findById(dto.getJogador().getPkId())
            .orElseThrow(
                () ->
                    new EntityNotFoundException(
                        "Jogador com ID " + dto.getJogador().getPkId() + " não encontrado."));

    Estatisticas estatisticas =
        estatisticasRepository
            .findById(dto.getEstatisticas().getPkId())
            .orElseThrow(
                () ->
                    new EntityNotFoundException(
                        "Estatísticas com ID "
                            + dto.getEstatisticas().getPkId()
                            + " não encontradas."));

    Golo golo = new Golo();
    golo.setPkId(dto.getPkId()); // Pode ser null para criação
    golo.setMinuteScored(dto.getMinuteScored());
    golo.setJogador(jogador);
    golo.setEstatisticas(estatisticas);

    return golo;
  }
}
