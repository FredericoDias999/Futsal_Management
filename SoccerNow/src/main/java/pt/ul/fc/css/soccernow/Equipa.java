package pt.ul.fc.css.soccernow;

import java.util.List;

import pt.ul.fc.css.soccernow.Interfaces.E_Equipa;
import pt.ul.fc.css.soccernow.entities.Jogador;

class Equipa implements E_Equipa{
    private int pkid;
    private String nome;
    private List<Jogador> jogadores;
    private List<Jogo> historicoJogo;
    private List<Conquista> conquistas;

    public Equipa(String nome, List<Jogador> jogadores) {
        this.nome = nome;
        this.jogadores = jogadores;
    }

    @Override
    public int getPkId() {
        return pkid;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public List<Jogador> getJogadores() {
        return jogadores;
    }

    @Override
    public void setJogadores(List<Jogador> jogadores) {
        this.jogadores = jogadores;
    }

    @Override
    public List<Jogo> getHistoricoJogo() {
        return historicoJogo;
    }

    @Override
    public void setHistoricoJogo(List<Jogo> historicoJogo) {
        this.historicoJogo = historicoJogo;
    }

    @Override
    public List<Conquista> getConquistas() {
        return conquistas;
    }

    @Override
    public void setConquistas(List<Conquista> conquistas) {
        this.conquistas = conquistas;
    }

    private static class Conquista {

        private int posicao; //1,2,3
        private String campeonato;

        public Conquista() {
        }
    }




}
