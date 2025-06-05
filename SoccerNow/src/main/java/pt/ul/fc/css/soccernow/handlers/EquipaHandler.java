package pt.ul.fc.css.soccernow.handlers;

import jakarta.persistence.EntityNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pt.ul.fc.css.soccernow.dto.EquipaDto;
import pt.ul.fc.css.soccernow.dto.JogadorDto;
import pt.ul.fc.css.soccernow.dto.TitularDto;
import pt.ul.fc.css.soccernow.entities.Equipa;
import pt.ul.fc.css.soccernow.entities.Jogador;
import pt.ul.fc.css.soccernow.entities.Titular;
import pt.ul.fc.css.soccernow.mappers.EquipaMapper;
import pt.ul.fc.css.soccernow.mappers.JogadorMapper;
import pt.ul.fc.css.soccernow.mappers.TitularMapper;
import pt.ul.fc.css.soccernow.repositories.EquipaRepository;
import pt.ul.fc.css.soccernow.repositories.JogadorRepository;
import pt.ul.fc.css.soccernow.repositories.JogoRepository;
import pt.ul.fc.css.soccernow.repositories.TitularRepository;

@Service
public class EquipaHandler{

  @Autowired private EquipaRepository equipaRepository;

  @Autowired private TitularRepository titularRepository;

  @Autowired private JogadorRepository jogadorRepository;
  @Autowired private JogoRepository jogoRepository;

  @Autowired private UtilizadorHandler utilizadorHandler;

  // Método para criar uma nova equipa
  public EquipaDto criarEquipa(String nome, List<JogadorDto> jogadores) {
    // Criar uma nova entidade Equipa
    Equipa equipa = new Equipa();
    equipa.setNome(nome);

    List<Jogador> jogadoresAssociados = new ArrayList<>();

    for (JogadorDto jogadorDto : jogadores) {
      if (jogadorDto.getId() == null) {
        throw new IllegalArgumentException(
            "Jogador precisa ter um ID para ser associado a uma equipa existente.");
      }

      Jogador jogadorExistente =
          jogadorRepository
              .findById(jogadorDto.getId())
              .orElseThrow(
                  () ->
                      new EntityNotFoundException(
                          "Jogador com ID " + jogadorDto.getId() + " não encontrado."));

      jogadoresAssociados.add(jogadorExistente);
    }

    equipa.setJogadores(jogadoresAssociados);

    Equipa equipaGuardada = equipaRepository.save(equipa);
    return toDto(equipaGuardada);
  }

  // Verificar se uma equipa existe por ID
  public boolean verificarEquipa(Long id) {
    return equipaRepository.existsById(id);
  }

  // Atualizar nome e jogadores da equipa
  public EquipaDto atualizarEquipa(Long id, String novoNome, List<JogadorDto> novosJogadores) {
    Optional<Equipa> optionalEquipa = equipaRepository.findById(id);

    if (optionalEquipa.isPresent()) {
      Equipa equipa = optionalEquipa.get();
      equipa.setNome(novoNome);

      // Convertendo JogadorDto para Jogador e mantendo a referência correta
      List<Jogador> jogadoresParaAtualizar =
          novosJogadores.stream()
              .map(JogadorMapper::toEntity) // Convertendo JogadorDto para Jogador
              .collect(Collectors.toList());

      // Limpar a lista de jogadores antigos, se necessário
      equipa.getJogadores().clear();
      equipa.getJogadores().addAll(jogadoresParaAtualizar);
      Equipa updatedEquipa = equipaRepository.save(equipa);

      return EquipaMapper.toDto(updatedEquipa); // Converte a entidade Equipa para DTO
    }
    return null;
  }

  // Remover uma equipa por ID
  public void removerEquipa(Long id) {
    Equipa equipa =
        equipaRepository
            .findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Equipa not found"));

    Titular titular = equipa.getEquipaInicial();

    if (titular != null && jogoRepository.existsByTitularCasaOrTitularFora(titular, titular)) {
      throw new IllegalStateException("This team has participated in games and cannot be deleted.");
    }

    // Disassociate jogadores
    equipa.getJogadores().clear();

    equipaRepository.delete(equipa);
  }

  // Procurar equipa pelo nome
  public EquipaDto procurarEquipaNome(String nome) {
    Equipa equipa = equipaRepository.findByNome(nome);
    return equipa != null
        ? EquipaMapper.toDto(equipa)
        : null; // Converte a entidade Equipa para DTO
  }

  public EquipaDto procurarEquipaId(Long id) {
    Optional<Equipa> equipa = equipaRepository.findById(id);
    return equipa.isPresent()
        ? EquipaMapper.toDto(equipa.get())
        : null; // Converte a entidade Equipa para DTO
  }

  // Método para converter de Equipa para EquipaDto (Deprecated)
  public EquipaDto toDto(Equipa equipa) {
    if (equipa == null) return null;

    EquipaDto equipaDto = new EquipaDto();
    equipaDto.setId(equipa.getId());
    equipaDto.setNome(equipa.getNome());
    if (equipa.getJogadores() != null) {
      equipaDto.setJogadores(
          equipa.getJogadores().stream()
              .map(jogador -> utilizadorHandler.mapToDtoP(jogador))
              .collect(Collectors.toList()));
    }

    return equipaDto;
  }

  // Método para converter de JogadorDto para Jogador (Deprecated)
  public Jogador toEntity(JogadorDto jogadorDto) {
    if (jogadorDto == null) return null;
    Jogador jogador = new Jogador();
    jogador.setNome(jogadorDto.getNome());
    jogador.setPosition(jogadorDto.getPosition());
    return jogador;
  }

  public List<EquipaDto> getAll() {
    List<Equipa> equipas = equipaRepository.findAll();
    return equipas.stream().map(this::toDto).toList();
  }

  public EquipaDto adicionarJogador(Long equipaId, Long jogadorId) {
    Optional<Equipa> equipaOpt = equipaRepository.findById(equipaId);
    Optional<Jogador> jogadorOpt = jogadorRepository.findById(jogadorId);

    if (equipaOpt.isPresent() && jogadorOpt.isPresent()) {
      Equipa equipa = equipaOpt.get();
      Jogador jogador = jogadorOpt.get();

      equipa.addJogador(jogador);

      equipaRepository.save(equipa);

      return EquipaMapper.toDto(equipa);
    }
    return null;
  }

  public EquipaDto removerJogador(Long equipaId, Long jogadorId) {
    Optional<Equipa> equipaOpt = equipaRepository.findById(equipaId);
    Optional<Jogador> jogadorOpt = jogadorRepository.findById(jogadorId);

    if (equipaOpt.isPresent() && jogadorOpt.isPresent()) {
      Equipa equipa = equipaOpt.get();
      Jogador jogador = jogadorOpt.get();

      equipa.removeJogador(jogador);

      equipaRepository.save(equipa);

      return EquipaMapper.toDto(equipa);
    }
    return null;
  }

  public EquipaDto adicionarTitular(Long equipaId, TitularDto titularDto) {
    if (titularDto.getNome() == null || titularDto.getNome().isBlank()) {
      throw new IllegalArgumentException("O nome do titular é obrigatório.");
    }

    if (titularDto.getGk() == null) {
      throw new IllegalArgumentException("O titular precisa de um guarda-redes.");
    }

    if (titularDto.getJogadores() == null || titularDto.getJogadores().size() > 5) {
      throw new IllegalArgumentException("O titular deve ter no maximo 5 jogadores.");
    }

    boolean gkInList =
        titularDto.getJogadores().stream()
            .anyMatch(j -> j.getId().equals(titularDto.getGk().getId()));

    if (!gkInList) {
      throw new IllegalArgumentException("O guarda-redes deve estar na lista de jogadores");
    }

    Optional<Equipa> equipaOpt = equipaRepository.findById(equipaId);

    if (equipaOpt.isPresent()) {
      Equipa equipa = equipaOpt.get();

      // Decide whether to allow replacement of existing titular
      if (equipa.getEquipaInicial() != null) {
        // Replace or throw error
        titularRepository.delete(equipa.getEquipaInicial());
      }

      // Map titular to entity and associate
      Titular titular = TitularMapper.toEntity(titularDto, equipa);

      Titular savedTitular = titularRepository.save(titular);
      equipa.setEquipaInicial(savedTitular);
      Equipa savedEquipa = equipaRepository.save(equipa);

      return EquipaMapper.toDto(savedEquipa);
    }

    return null;
  }

    public List<EquipaDto> filterByName(String nome){
    List<Equipa> equipas = equipaRepository.findByNomeContainingIgnoreCase(nome);
    return equipas == null ? null : equipas.stream().map(EquipaDto::fromEntity).toList();
  }
  public List<EquipaDto> filterByNumJogadores(int numJogadores){
    List<Equipa> equipas = equipaRepository.findByNumeroJogadores(numJogadores);
    return equipas == null ? null : equipas.stream().map(EquipaDto::fromEntity).toList(); 
  }

  public List<EquipaDto> filterByNumeroConquistas(int numConquistas){
    List<Equipa> equipas = equipaRepository.findByNumeroConquistas(numConquistas);
    return equipas == null ? null : equipas.stream().map(EquipaDto::fromEntity).toList(); 
  }

  public List<EquipaDto> filterByNumeroVitorias(long numVitorias){
    List<Equipa> equipas = equipaRepository.findByNumeroVitorias(numVitorias);
    return equipas == null ? null : equipas.stream().map(EquipaDto::fromEntity).toList(); 
  }

  public List<EquipaDto> filterByNumeroEmpates(long numEmpates){
    List<Equipa> equipas = equipaRepository.findByNumeroEmpates(numEmpates);
    return equipas == null ? null : equipas.stream().map(EquipaDto::fromEntity).toList(); 
  }

  public List<EquipaDto> filterByNumeroDerrotas(long numDerrotas){
    List<Equipa> equipas = equipaRepository.findByNumeroDerrotas(numDerrotas);
    return equipas == null ? null : equipas.stream().map(EquipaDto::fromEntity).toList(); 
  }

  public List<EquipaDto> filterByMissingPosition(){
    List<Equipa> equipas = equipaRepository.findTeamsMissingGoalkeeper();
    return equipas == null ? Collections.emptyList() : 
           equipas.stream().map(EquipaDto::fromEntity).toList();
  }

  public List<EquipaDto> filterByGoalkeeper(){
    List<Equipa> equipas = equipaRepository.findTeamsWithGoalkeeper();
    return equipas == null ? Collections.emptyList() : 
           equipas.stream().map(EquipaDto::fromEntity).toList();
  }

}
