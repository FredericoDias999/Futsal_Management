package pt.ul.fc.css.soccernow;

import java.util.ArrayList;
import java.util.List;

import pt.ul.fc.css.soccernow.entities.Jogador;

public class Equipa_Handler {

    private List<Equipa> equipas;

    public Equipa_Handler() {
        this.equipas = new ArrayList<Equipa>();
    }

    public void criarEquipa(String nome, List<Jogador> jogadores) {
        Equipa equipa = new Equipa(nome, jogadores);
        equipas.add(equipa);
    }

    public boolean verificarEquipa(Equipa equipa) {
        return equipas.contains(equipa);
    }

    public void atualizarEquipa(Equipa equipa, String novoNome, List<Jogador> jogadores) {
        if (equipa != null) {
            equipa.setNome(novoNome);
            equipa.setJogadores(jogadores);
        }
    }

    public void removeEquipa(int id) {
        equipas.remove(id);
    }

    public Equipa procurarEquipa(int id) {
        return equipas.get(equipas.id); 
    }
 
}
