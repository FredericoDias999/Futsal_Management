package pt.ul.fc.css.soccernow.handlers;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import jakarta.persistence.EntityNotFoundException;
import pt.ul.fc.css.soccernow.dto.EquipaDto;
import pt.ul.fc.css.soccernow.dto.JogadorDto;
import pt.ul.fc.css.soccernow.entities.Equipa;
import pt.ul.fc.css.soccernow.entities.Jogador;	
import pt.ul.fc.css.soccernow.repositories.EquipaRepository;
import pt.ul.fc.css.soccernow.repositories.JogadorRepository;

@Service
public class Equipa_Handler {

    @Autowired
    private EquipaRepository equipaRepository;

    @Autowired
    private JogadorRepository jogadorRepository;

    @Autowired
    private Utilizador_Handler utilizadorHandler; 

    // Método para criar uma nova equipa
    public EquipaDto criarEquipa(String nome, List<JogadorDto> jogadores) {
        // Criar uma nova entidade Equipa
        Equipa equipa = new Equipa();
        equipa.setNome(nome);
    
        List<Jogador> jogadoresAssociados = new ArrayList<>();
    
        for (JogadorDto jogadorDto : jogadores) {
            if (jogadorDto.getPkId() == null) {
                throw new IllegalArgumentException("Jogador precisa ter um ID para ser associado a uma equipa existente.");
            }
    
            Jogador jogadorExistente = jogadorRepository.findById(jogadorDto.getPkId())
                .orElseThrow(() -> new EntityNotFoundException("Jogador com ID " + jogadorDto.getPkId() + " não encontrado."));
    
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
            List<Jogador> jogadoresParaAtualizar = novosJogadores.stream()
                .map(this::toEntity)  // Convertendo JogadorDto para Jogador
                .collect(Collectors.toList());
    
            // Limpar a lista de jogadores antigos, se necessário
            equipa.getJogadores().clear();
            equipa.getJogadores().addAll(jogadoresParaAtualizar);
            Equipa updatedEquipa = equipaRepository.save(equipa);
            
            return toDto(updatedEquipa); // Converte a entidade Equipa para DTO
        }
        return null;
    }
    

    // Remover uma equipa por ID
    public void removerEquipa(Long id) {
        equipaRepository.deleteById(id);
    }

    // Procurar equipa pelo nome
    public EquipaDto procurarEquipaNome(String nome) {
        Equipa equipa = equipaRepository.findByNome(nome);
        return equipa != null ? toDto(equipa) : null; // Converte a entidade Equipa para DTO
    }


    public EquipaDto procurarEquipaId(Long id) {
        Optional<Equipa> equipa = equipaRepository.findById(id);
        return equipa.isPresent() ? toDto(equipa.get()) : null; // Converte a entidade Equipa para DTO
    }
    

    // Método para converter de Equipa para EquipaDto
    public EquipaDto toDto(Equipa equipa) {
        if (equipa == null) return null;
    
        EquipaDto equipaDto = new EquipaDto();
        equipaDto.setPkId(equipa.getPkId()); // <-- ESTA LINHA É ESSENCIAL
        equipaDto.setNome(equipa.getNome());
        equipaDto.setJogadores(
            equipa.getJogadores().stream()
                  .map(jogador -> utilizadorHandler.mapToDtoP(jogador))
                  .collect(Collectors.toList())
        );
    
        return equipaDto;
    }
    

    // Método para converter de JogadorDto para Jogador
    public Jogador toEntity(JogadorDto jogadorDto) {
        if (jogadorDto == null) return null;
        Jogador jogador = new Jogador();
        jogador.setNome(jogadorDto.getNome());
        jogador.setPosition(jogadorDto.getPosition());
        return jogador;
    }
}