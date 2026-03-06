package pt.ul.fc.css.soccernow.handlers;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.ul.fc.css.soccernow.dto.JogadorDto;
import pt.ul.fc.css.soccernow.entities.Jogador;
import pt.ul.fc.css.soccernow.mappers.JogadorMapper;
import pt.ul.fc.css.soccernow.repositories.JogadorRepository;

@Service
public class JogadorHandler extends BaseHandler<Jogador, JogadorDto> {

  @Autowired private JogadorRepository jogadorRepository;

  @Override
  protected JogadorRepository getRepository() {
    return jogadorRepository;
  }

  @Override
  protected JogadorDto toDto(Jogador jogador) {
    return JogadorMapper.toDto(jogador);
  }

  @Override
  protected Jogador toEntity(JogadorDto dto) {
    return JogadorMapper.toEntity(dto);
  }

  @Override
  protected void updateEntityFields(Jogador jogador, JogadorDto dto) {
    jogador.setNome(dto.getNome());
    jogador.setPosition(dto.getPosition());
  }

  @Override
  @Transactional
  public boolean delete(Long id) {
    Optional<Jogador> optionalJogador = getRepository().findById(id);
    if (optionalJogador.isPresent()) {
      Jogador jogador = optionalJogador.get();
      jogador.setDeleted(true);
      getRepository().save(jogador);
      return true;
    }
    return false;
  }

  // Filters
  public List<JogadorDto> filtrarPorNome(String nome) {
    List<Jogador> jogadores = jogadorRepository.findByNomeContainingIgnoreCase(nome);

    return jogadores == null
        ? Collections.emptyList()
        : jogadores.stream().map(JogadorMapper::toDto).toList();
  }

  public List<JogadorDto> filtrarPorPosicao(boolean isGk) {
    List<Jogador> jogadores = jogadorRepository.findByIsGk(isGk);

    return jogadores == null
        ? Collections.emptyList()
        : jogadores.stream().map(JogadorMapper::toDto).toList();
  }

  public List<JogadorDto> filtrarPorNumGolos(long numGolos) {
    List<Jogador> jogadores = jogadorRepository.findByNumGolos(numGolos);

    return jogadores == null
        ? Collections.emptyList()
        : jogadores.stream().map(JogadorMapper::toDto).toList();
  }

  public List<JogadorDto> filtrarPorNumCartoes(long numCartoes) {
    List<Jogador> jogadores = jogadorRepository.findByNumCartoes(numCartoes);

    return jogadores == null
        ? Collections.emptyList()
        : jogadores.stream().map(JogadorMapper::toDto).toList();
  }

  public List<JogadorDto> filtrarPorNumJogosRealizados(long numJogos) {
    List<Jogador> jogadores = jogadorRepository.findByNumJogosRealizados(numJogos);

    return jogadores == null
        ? Collections.emptyList()
        : jogadores.stream().map(JogadorMapper::toDto).toList();
  }
}
