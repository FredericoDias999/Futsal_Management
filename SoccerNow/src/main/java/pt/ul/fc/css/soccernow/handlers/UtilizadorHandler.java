package pt.ul.fc.css.soccernow.handlers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pt.ul.fc.css.soccernow.dto.ArbitroDto;
import pt.ul.fc.css.soccernow.dto.JogadorDto;
import pt.ul.fc.css.soccernow.dto.UtilizadorDto;
import pt.ul.fc.css.soccernow.entities.Arbitro;
import pt.ul.fc.css.soccernow.entities.Jogador;
import pt.ul.fc.css.soccernow.entities.Utilizador;
import pt.ul.fc.css.soccernow.repositories.UtilizadorRepository;

@Service
public class UtilizadorHandler {

  @Autowired private UtilizadorRepository utilizadorRepository;

  public List<UtilizadorDto> getAll() {
    List<Utilizador> customers = utilizadorRepository.findAll();
    return customers.stream().map(this::mapToDto).toList();
  }

  public UtilizadorDto searchUtilizador(Long id) {
    Optional<Utilizador> userOpt = utilizadorRepository.findById(id);
    return userOpt.isEmpty() ? null : mapToDto(userOpt.get());
  }

  public UtilizadorDto removeUtilizador(Long id) {
    Utilizador user = utilizadorRepository.findById(id).orElse(null);
    if (user == null) return null;

    utilizadorRepository.deleteById(id);
    UtilizadorDto dto = new UtilizadorDto(user.getId(), user.getNome());
    dto.setDeleted(true);
    return dto; 
  }
  

  public UtilizadorDto mapToDto(Utilizador utilizador) {
    UtilizadorDto utilizadorDto = new UtilizadorDto();
    utilizadorDto.setId(utilizador.getId());
    utilizadorDto.setNome(utilizador.getNome());
    utilizadorDto.setDeleted(utilizador.isDeleted());
    return utilizadorDto;
  }

  public JogadorDto mapToDtoP(Jogador jogador) {
    JogadorDto jogadorDto = new JogadorDto();
    jogadorDto.setId(jogador.getId());
    jogadorDto.setNome(jogador.getNome());
    jogadorDto.setPosition(jogador.getPosition());
    jogadorDto.setDeleted(jogador.isDeleted());
    return jogadorDto;
  }

  public ArbitroDto mapToDtoA(Arbitro arbitro) {
    ArbitroDto arbitroDto = new ArbitroDto();
    arbitroDto.setId(arbitro.getId());
    arbitroDto.setNome(arbitro.getNome());
    arbitroDto.setCertificado(arbitro.isCertificado());
    arbitroDto.setDeleted(arbitro.isDeleted());
    return arbitroDto;
  }
}
