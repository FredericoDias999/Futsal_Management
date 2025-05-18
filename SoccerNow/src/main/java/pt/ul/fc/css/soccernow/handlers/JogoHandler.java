package pt.ul.fc.css.soccernow.handlers;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import pt.ul.fc.css.soccernow.dto.*;
import pt.ul.fc.css.soccernow.entities.*;
import pt.ul.fc.css.soccernow.repositories.ArbitroRepository;
import pt.ul.fc.css.soccernow.repositories.EquipaRepository;
import pt.ul.fc.css.soccernow.repositories.JogoRepository;

@Component
public class JogoHandler extends BaseHandler<Jogo, JogoDto> {

  private final JogoRepository jogoRepository;

  @Autowired private ArbitroRepository arbitroRepository;

  @Autowired private EquipaRepository EquipaRepository;

  public JogoHandler(JogoRepository jogoRepository) {
    this.jogoRepository = jogoRepository;
  }

  @Override
  protected JogoRepository getRepository() {
    return jogoRepository;
  }

  @Override
  protected JogoDto toDto(Jogo jogo) {
    return JogoDto.fromEntity(jogo);
  }

  @Override
  protected Jogo toEntity(JogoDto dto) {
    Jogo jogo = new Jogo();

    jogo.setAmigavel(dto.isAmigavel());

    Arbitro arbitroPrincipal =
        arbitroRepository
            .findById(dto.getArbitroPrincipalId())
            .orElseThrow(() -> new IllegalArgumentException("Árbitro principal não encontrado"));

    Equipa equipaCasa =
        EquipaRepository.findById(dto.getEquipaCasaId())
            .orElseThrow(() -> new IllegalArgumentException("Equipa A não encontrada"));

    Equipa equipaFora =
        EquipaRepository.findById(dto.getEquipaForaId())
            .orElseThrow(() -> new IllegalArgumentException("Equipa B não encontrada"));

    jogo.setDate(dto.getDate());

    jogo.setArbitroPrincipal(arbitroPrincipal);

    jogo.setEquipaCasa(equipaCasa);
    jogo.setEquipaFora(equipaFora);

    List<Arbitro> arbitros =
        dto.getArbitrosIds().stream()
            .map(
                arbitroDto ->
                    arbitroRepository
                        .findById(arbitroDto)
                        .orElseThrow(
                            () -> new IllegalArgumentException("Árbitro auxiliar não encontrado")))
            .toList();
    jogo.setArbitros(arbitros);

    return jogo;
  }

  @Override
  public JogoDto add(JogoDto dto) {
    Jogo jogo = toEntity(dto);
    jogo = getRepository().save(jogo);
    return toDto(jogo);
  }

  @Override
  protected void updateEntityFields(Jogo jogo, JogoDto dto) {
    jogo.setDate(dto.getDate());

    jogo.setAmigavel(dto.isAmigavel());

    Arbitro arbitroPrincipal =
        arbitroRepository
            .findById(dto.getArbitroPrincipalId())
            .orElseThrow(() -> new IllegalArgumentException("Árbitro principal não encontrado"));
    jogo.setArbitroPrincipal(arbitroPrincipal);

    List<Arbitro> arbitros =
        dto.getArbitrosIds().stream()
            .map(
                arbitroDto ->
                    arbitroRepository
                        .findById(arbitroDto)
                        .orElseThrow(
                            () -> new IllegalArgumentException("Árbitro auxiliar não encontrado")))
            .collect(Collectors.toList());
    jogo.setArbitros(arbitros);

    Equipa equipaCasa =
        EquipaRepository.findById(dto.getEquipaCasaId())
            .orElseThrow(() -> new IllegalArgumentException("Equipa Casa não encontrada"));
    Equipa equipaFora =
        EquipaRepository.findById(dto.getEquipaForaId())
            .orElseThrow(() -> new IllegalArgumentException("Equipa Fora não encontrada"));

    jogo.setEquipaCasa(equipaCasa);
    jogo.setEquipaFora(equipaFora);
  }
}
