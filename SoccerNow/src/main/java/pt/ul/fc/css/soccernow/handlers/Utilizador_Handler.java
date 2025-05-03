package pt.ul.fc.css.soccernow.handlers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import pt.ul.fc.css.soccernow.dto.ArbitroDto;
import pt.ul.fc.css.soccernow.dto.JogadorDto;
import pt.ul.fc.css.soccernow.dto.UtilizadorDto;
import pt.ul.fc.css.soccernow.entities.Arbitro;
import pt.ul.fc.css.soccernow.entities.Jogador;
import pt.ul.fc.css.soccernow.entities.Utilizador;
import pt.ul.fc.css.soccernow.repositories.ArbitroRepository;
import pt.ul.fc.css.soccernow.repositories.JogadorRepository;
import pt.ul.fc.css.soccernow.repositories.UtilizadorRepository;



@Service
public class Utilizador_Handler {

    @Autowired
    private UtilizadorRepository utilizadorRepository;
    @Autowired
    private ArbitroRepository arbitroRepository;
    @Autowired
    private JogadorRepository jogadorRepository;

    public List<UtilizadorDto> getAllUsers() {
        List<Utilizador> customers = utilizadorRepository.findAll();
        return customers.stream()
                .map(this::mapToDto)
                .toList();
    }

    public List<JogadorDto> getAllPlayers() {
        List<Jogador> customers = jogadorRepository.findAll();
        return customers.stream()
                .map(this::mapToDtoP)
                .toList();
    }

    public List<ArbitroDto> getAllRefs() {
        List<Arbitro> customers = arbitroRepository.findAll();
        return customers.stream()
                .map(this::mapToDtoA)
                .toList();
    }

    @Transactional
    public UtilizadorDto registarUtilizador(UtilizadorDto userDto) {
        Utilizador user = new Utilizador();
        user.setNome(userDto.getNome());
        if (verificarUtilizador(user)) {
            Utilizador savedUtilizador = utilizadorRepository.save(user);
            userDto.setPkId(savedUtilizador.getPkId());
            return userDto;   
        } else {
           return null;
        }
    }

    @Transactional
    public JogadorDto registarJogador(JogadorDto jDto){
        Jogador player = new Jogador();
        player.setNome(jDto.getNome());
        player.setPosition(jDto.getPosition());
        Jogador savedPlayer = jogadorRepository.save(player);
        jDto.setPkId(savedPlayer.getPkId());
        return jDto;
    }

    @Transactional
    public ArbitroDto registarArbitro(ArbitroDto refDto){
        Arbitro ref = new Arbitro();
        ref.setNome(refDto.getNome());
        ref.setHas_certificado(refDto.isHas_certificado());
        Arbitro savedRef = arbitroRepository.save(ref);
        refDto.setPkId(savedRef.getPkId());
        return refDto;
    }

    public boolean verificarUtilizador(Utilizador u) {
        String name = u.getNome();
        System.out.println("Verifying user: " + u.getNome());
        return name != null && !name.isEmpty();
    }

    public UtilizadorDto updateUtilizador(UtilizadorDto user){
        Optional<Utilizador> optional = utilizadorRepository.findById(user.getPkId());
        if (optional.isPresent()) {
            Utilizador u = optional.get();
            u.setNome(user.getNome());
            Utilizador updated = utilizadorRepository.save(u);

            UtilizadorDto updatedDto = new UtilizadorDto();
            updatedDto.setPkId(updated.getPkId());
            updatedDto.setNome(updated.getNome());
            return updatedDto;
        }
        return null;
    }

    public UtilizadorDto removeUtilizador(Long pkid){
        Optional<Utilizador> userOpt = utilizadorRepository.findById(pkid);
        if (userOpt.isPresent()) {
            UtilizadorDto dto = mapToDto(userOpt.get());
            utilizadorRepository.deleteById(pkid);
            return dto;
        }
        return null;  
    }

    public JogadorDto removeJogador(Long pkid){
        Optional<Jogador> userOpt = jogadorRepository.findById(pkid);
        if (userOpt.isPresent()) {
            JogadorDto dto = mapToDtoP(userOpt.get());
            utilizadorRepository.deleteById(pkid);
            return dto;
        }
        return null;  
    }

    public ArbitroDto removeArbitro(Long pkid){
        Optional<Arbitro> userOpt = arbitroRepository.findById(pkid);
        if (userOpt.isPresent()) {
            ArbitroDto dto = mapToDtoA(userOpt.get());
            utilizadorRepository.deleteById(pkid);
            return dto;
        }
        return null;  
    }
    
    public UtilizadorDto searchUtilizador(Long pkid){
       Optional<Utilizador> userOpt = utilizadorRepository.findById(pkid);
       return userOpt.isEmpty() ? null : mapToDto(userOpt.get());
    }

    public JogadorDto searchPlayer(Long pkid){
        Optional<Jogador> userOpt = jogadorRepository.findById(pkid);
        return userOpt.isEmpty() ? null : mapToDtoP(userOpt.get());
    }

    public ArbitroDto searchArbitro(Long pkid){
        Optional<Arbitro> userOpt = arbitroRepository.findById(pkid);
        return userOpt.isEmpty() ? null : mapToDtoA(userOpt.get());
    }

    public UtilizadorDto mapToDto(Utilizador utilizador) {
        UtilizadorDto UtilizadorDto = new UtilizadorDto();
        UtilizadorDto.setPkId(utilizador.getPkId());
        UtilizadorDto.setNome(utilizador.getNome());
        return UtilizadorDto;
    }

    public JogadorDto mapToDtoP(Jogador jogador) {
        JogadorDto JogadorDto = new JogadorDto();
        JogadorDto.setPkId(jogador.getPkId());
        JogadorDto.setNome(jogador.getNome());
        return JogadorDto;
    }

    public ArbitroDto mapToDtoA(Arbitro arbitro) {
        ArbitroDto arbitroDto = new ArbitroDto();
        arbitroDto.setPkId(arbitro.getPkId());
        arbitroDto.setNome(arbitro.getNome());
        return arbitroDto;
    }

}
