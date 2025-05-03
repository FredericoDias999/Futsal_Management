package pt.ul.fc.css.soccernow;

import java.util.ArrayList;
import java.util.List;

import pt.ul.fc.css.soccernow.entities.Jogador;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

import pt.ul.fc.css.soccernow.repositories.EquipaRepository;

@Service
public class Equipa_Handler {

    private final EquipaRepository equipaRepository;

    public Equipa_Handler(EquipaRepository equipaRepository) {
        this.equipaRepository = equipaRepository;
    }

    public Equipa criarEquipa(Equipa equipa) {
        return equipaRepository.save(equipa);
    }

    public List<Equipa> listarEquipas() {
        return equipaRepository.findAll();
    }

    public Optional<Equipa> obterEquipaPorId(Long id) {
        return equipaRepository.findById(id);
    }

    public void removerEquipa(Long id) {
        equipaRepository.deleteById(id);
    }

    public Equipa atualizarEquipa(Long id, String novoNome) {
        Equipa equipa = equipaRepository.findById(id).orElseThrow();
        equipa.setNome(novoNome);
        return equipaRepository.save(equipa);
    }
}
