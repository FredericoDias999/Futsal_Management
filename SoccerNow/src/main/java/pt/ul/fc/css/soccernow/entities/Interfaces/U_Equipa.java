package pt.ul.fc.css.soccernow.Interfaces;

import java.util.List;

import pt.ul.fc.css.soccernow.Jogador;
import pt.ul.fc.css.soccernow.Jogo;

public interface U_Equipa {
    
    public Long getPkId();

    public String getNome();

    public void setNome(String nome);

    public List<Jogador> getJogadores();
    
    public void setJogadores(List<Jogador> jogadores);

    public Titular getTitulares();

    public void setTitulares(Titular equipaInicial);

    public List<Jogo> getHistoricoJogo();

    public void setHistoricoJogo(List<Jogo> historicoJogo);

    public List<Conquista> getConquistas();

    public void setConquistas(List<Conquista> conquistas);

}
