package pt.ul.fc.css.soccernow.handlers;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.ul.fc.css.soccernow.dto.JogadorDto;
import pt.ul.fc.css.soccernow.entities.Jogador;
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
    return JogadorDto.fromEntity(jogador);
  }

  @Override
  protected Jogador toEntity(JogadorDto dto) {
    return dto.toEntity();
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
}
