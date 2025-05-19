package pt.ul.fc.css.soccernow.handlers;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pt.ul.fc.css.soccernow.dto.ArbitroDto;
import pt.ul.fc.css.soccernow.dto.JogadorDto;
import pt.ul.fc.css.soccernow.dto.UtilizadorDto;
import pt.ul.fc.css.soccernow.entities.*;
import pt.ul.fc.css.soccernow.repositories.*;

@Service
public class UtilizadorHandler {

  @Autowired private UtilizadorRepository utilizadorRepository;
  @Autowired private ArbitroRepository arbitroRepository;
  @Autowired private JogadorRepository jogadorRepository;

  @Autowired private CartaoRepository cartaoRepository;
  @Autowired private GoloRepository goloRepository;
  @Autowired private EquipaRepository equipaRepository;
  @Autowired private TitularRepository titularRepository;

  public List<UtilizadorDto> getAllUsers() {
    List<Utilizador> customers = utilizadorRepository.findAll();
    return customers.stream().map(this::mapToDto).toList();
  }

  public List<JogadorDto> getAllPlayers() {
    List<Jogador> customers = jogadorRepository.findAll();
    return customers.stream().map(this::mapToDtoP).toList();
  }

  public List<ArbitroDto> getAllRefs() {
    List<Arbitro> customers = arbitroRepository.findAll();
    return customers.stream().map(this::mapToDtoA).toList();
  }

  @Transactional
  public UtilizadorDto registarUtilizador(UtilizadorDto userDto) {
    Utilizador user = new Utilizador();
    user.setNome(userDto.getNome());
    if (verificarUtilizador(user)) {
      Utilizador savedUtilizador = utilizadorRepository.save(user);
      userDto.setId(savedUtilizador.getId());
      return userDto;
    } else {
      return null;
    }
  }

  @Transactional
  public JogadorDto registarJogador(JogadorDto jDto) {
    Jogador player = new Jogador();
    player.setNome(jDto.getNome());
    player.setPosition(jDto.getPosition());
    Jogador savedPlayer = jogadorRepository.save(player);
    jDto.setId(savedPlayer.getId());
    return jDto;
  }

  @Transactional
  public ArbitroDto registarArbitro(ArbitroDto refDto) {
    Arbitro ref = new Arbitro();
    ref.setNome(refDto.getNome());
    ref.setCertificado(refDto.isCertificado());
    Arbitro savedRef = arbitroRepository.save(ref);
    refDto.setId(savedRef.getId());
    return refDto;
  }

  public boolean verificarUtilizador(Utilizador u) {
    String name = u.getNome();
    System.out.println("Verifying user: " + u.getNome());
    return name != null && !name.isEmpty();
  }

  public UtilizadorDto updateUtilizador(UtilizadorDto user) {
    Optional<Utilizador> optional = utilizadorRepository.findById(user.getId());
    if (optional.isPresent()) {
      Utilizador u = optional.get();
      u.setNome(user.getNome());
      Utilizador updated = utilizadorRepository.save(u);

      UtilizadorDto updatedDto = new UtilizadorDto();
      updatedDto.setId(updated.getId());
      updatedDto.setNome(updated.getNome());
      return updatedDto;
    }
    return null;
  }

  @Transactional
  public UtilizadorDto removeUtilizador(Long id) {
    Optional<Utilizador> userOpt = utilizadorRepository.findById(id);
    if (userOpt.isPresent()) {
      Utilizador utilizador = userOpt.get();
      utilizador.setDeleted(true); // Soft delete
      utilizadorRepository.save(utilizador);
      return mapToDto(utilizador);
    }
    return null;
  }

  @Transactional
  public JogadorDto removeJogador(Long id) {
    Optional<Jogador> userOpt = jogadorRepository.findById(id);
    if (userOpt.isPresent()) {
      Jogador jogador = userOpt.get();
      jogador.setDeleted(true); // Soft delete
      jogadorRepository.save(jogador);
      return mapToDtoP(jogador);
    }
    return null;
  }

  @Transactional
  public ArbitroDto removeArbitro(Long id) {
    Optional<Arbitro> userOpt = arbitroRepository.findById(id);
    if (userOpt.isPresent()) {
      Arbitro arbitro = userOpt.get();
      arbitro.setDeleted(true); // Soft delete
      arbitroRepository.save(arbitro);
      return mapToDtoA(arbitro);
    }
    return null;
  }

  public UtilizadorDto searchUtilizador(Long id) {
    Optional<Utilizador> userOpt = utilizadorRepository.findById(id);
    return userOpt.isEmpty() ? null : mapToDto(userOpt.get());
  }

  public JogadorDto searchPlayer(Long id) {
    Optional<Jogador> userOpt = jogadorRepository.findById(id);
    return userOpt.isEmpty() ? null : mapToDtoP(userOpt.get());
  }

  public ArbitroDto searchArbitro(Long id) {
    Optional<Arbitro> userOpt = arbitroRepository.findById(id);
    return userOpt.isEmpty() ? null : mapToDtoA(userOpt.get());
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
