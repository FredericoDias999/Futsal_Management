package pt.ul.fc.css.soccernow.Interfaces;

import java.util.List;

import pt.ul.fc.css.soccernow.Jogador;
import pt.ul.fc.css.soccernow.Jogo;

public interface E_Equipa {
    
    public int getPkId();

    public String getNome();

    public void setNome(String nome);

    public List<Jogador> getJogadores();
    
    public void setJogadores(List<Jogador> jogadores);

    public List<Jogo> getHistoricoJogo();

    public void setHistoricoJogo(List<Jogo> historicoJogo);

    public List<Conquista> getConquistas();

    public void setConquistas(List<Conquista> conquistas);

}
