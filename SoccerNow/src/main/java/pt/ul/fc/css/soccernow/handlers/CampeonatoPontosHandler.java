package pt.ul.fc.css.soccernow.handlers;

import java.util.*;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import pt.ul.fc.css.soccernow.dto.CampeonatoPontosDto;
import pt.ul.fc.css.soccernow.dto.PontuacaoDto;
import pt.ul.fc.css.soccernow.entities.CampeonatoPontos;
import pt.ul.fc.css.soccernow.entities.Equipa;
import pt.ul.fc.css.soccernow.entities.Jogo;
import pt.ul.fc.css.soccernow.entities.Pontuacao;
import pt.ul.fc.css.soccernow.repositories.CampeonatoPontosRepository;
import pt.ul.fc.css.soccernow.repositories.EquipaRepository;
import pt.ul.fc.css.soccernow.repositories.JogoRepository;

@Component
public class CampeonatoPontosHandler extends BaseHandler<CampeonatoPontos, CampeonatoPontosDto> {

    private final CampeonatoPontosRepository campeonatoPontosRepository;

    @Autowired private EquipaRepository equipaRepository;

    @Autowired private JogoRepository jogoRepository;

    public CampeonatoPontosHandler(CampeonatoPontosRepository campeonatoPontosRepository) {
        this.campeonatoPontosRepository = campeonatoPontosRepository;
    }

    @Override
    protected CampeonatoPontosRepository getRepository() {
        return campeonatoPontosRepository;
    }

    @Override
    protected CampeonatoPontosDto toDto(CampeonatoPontos campeonato) {
        return CampeonatoPontosDto.fromEntity(campeonato);
    }

    @Override
    protected CampeonatoPontos toEntity(CampeonatoPontosDto dto) {
        CampeonatoPontos campeonato = new CampeonatoPontos();

        List<Equipa> equipas =
            dto.getEquipasIds().stream()
                .map(
                    id ->
                        equipaRepository
                            .findById(id)
                            .orElseThrow(
                                () ->
                                    new IllegalArgumentException(
                                        "Equipa com ID " + id + " não encontrada")))
                .toList();
        campeonato.setEquipas(equipas);

        List<Jogo> jogos =
            dto.getJogosIds().stream()
                .map(
                    id ->
                        jogoRepository
                            .findById(id)
                            .orElseThrow(
                                () ->
                                    new IllegalArgumentException(
                                        "Jogo com ID " + id + " não encontrado")))
                .toList();
        campeonato.setJogos(jogos);

        List<Pontuacao> pontuacoes = new ArrayList<>();
        for (PontuacaoDto pDto : dto.getPontuacoes()) {
        Equipa equipa =
            equipaRepository
                .findById(pDto.getEquipaId())
                .orElseThrow(
                    () ->
                        new IllegalArgumentException(
                            "Equipa com ID " + pDto.getEquipaId() + " não encontrada"));

        Pontuacao p = new Pontuacao();
        p.setEquipaId(equipa.getId());
        p.setPontos(pDto.getPontos());
        pontuacoes.add(p);
        }
        campeonato.setPontuacoes(pontuacoes);

        return campeonato;
    }

    @Override
    protected void updateEntityFields(CampeonatoPontos campeonato, CampeonatoPontosDto dto) {
        List<Equipa> equipas =
            dto.getEquipasIds().stream()
                .map(
                    id ->
                        equipaRepository
                            .findById(id)
                            .orElseThrow(
                                () ->
                                    new IllegalArgumentException(
                                        "Equipa com ID " + id + " não encontrada")))
                .collect(Collectors.toCollection(ArrayList::new));
        campeonato.setEquipas(equipas);

        List<Jogo> jogos =
            dto.getJogosIds().stream()
                .map(
                    id ->
                        jogoRepository
                            .findById(id)
                            .orElseThrow(
                                () ->
                                    new IllegalArgumentException(
                                        "Jogo com ID " + id + " não encontrado")))
                .collect(Collectors.toCollection(ArrayList::new));
        campeonato.setJogos(jogos);

        List<Pontuacao> pontuacoes = new ArrayList<>();
        for (PontuacaoDto pDto : dto.getPontuacoes()) {
        Equipa equipa =
            equipaRepository
                .findById(pDto.getEquipaId())
                .orElseThrow(
                    () ->
                        new IllegalArgumentException(
                            "Equipa com ID " + pDto.getEquipaId() + " não encontrada"));

        Pontuacao p = new Pontuacao();
        p.setEquipaId(equipa.getId());
        p.setPontos(pDto.getPontos());
        pontuacoes.add(p);
        }
        campeonato.setPontuacoes(pontuacoes);
    }

    public List<CampeonatoPontosDto> filterByName(String nome){
        List<CampeonatoPontos> campeonatoPontos = campeonatoPontosRepository.findByNomeContainingIgnoreCase(nome);
        return campeonatoPontos == null ? null : campeonatoPontos.stream().map(CampeonatoPontosDto::fromEntity).toList();
    }

    public List<CampeonatoPontosDto> filterByEquipa(Long equipaId){
        List<CampeonatoPontos> campeonatoPontos = campeonatoPontosRepository.findByEquipaId(equipaId);
        return campeonatoPontos == null ? null : campeonatoPontos.stream().map(CampeonatoPontosDto::fromEntity).toList();
    }
    
    public List<CampeonatoPontosDto> filterByGame(Integer numJogoRealizados, Integer numJogoPorRealizar){
        List<CampeonatoPontos> campeonatoPontos = campeonatoPontosRepository.findByNumJogosRealizadosAndPorRealizar(numJogoRealizados, numJogoPorRealizar);
        return campeonatoPontos == null ? null : campeonatoPontos.stream().map(CampeonatoPontosDto::fromEntity).toList();
    }
}
