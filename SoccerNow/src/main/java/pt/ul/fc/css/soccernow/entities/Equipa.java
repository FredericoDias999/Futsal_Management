package pt.ul.fc.css.soccernow;

import java.util.List;

import jakarta.persistence.*;
import pt.ul.fc.css.soccernow.Interfaces.U_Equipa;

public class Equipa implements U_Equipa{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pkId;

    private String nome;

    // Todos os jogadores da equipa
    @ManyToMany
    @JoinTable(
        name = "equipa_jogador",
        joinColumns = @JoinColumn(name = "equipa_id"),
        inverseJoinColumns = @JoinColumn(name = "jogador_id")
    )
    private List<Jogador> jogadores;

    // Titulares por jogo
    @OneToMany(mappedBy = "equipa", cascade = CascadeType.ALL, orphanRemoval = true)
    private Titular equipaInicial;


    private List<Jogo> historicoJogo;

    @OneToMany(mappedBy = "equipa", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Conquista> conquistas;
    public Equipa(String nome, List<Jogador> jogadores) {
        this.nome = nome;
        this.jogadores = jogadores;
    }

    public Equipa(String nome, List<Jogador> jogadores, Titular equipaInicial) {
        this.nome = nome;
        this.jogadores = jogadores;
        this.equipaInicial = equipaInicial;
    }

    public Long getPkId() {
        return pkId;
    }

    public void setPkId(Long pkId) {
        this.pkId = pkId;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Jogador> getJogadores() {
        return jogadores;
    }

    public void setJogadores(List<Jogador> jogadores) {
        this.jogadores = jogadores;
    }

    public Titular getTitulares() {
        return equipaInicial;
    }

    public void setTitulares(Titular equipaInicial) {
        this.equipaInicial = equipaInicial;
    }

    public List<Jogo> getHistoricoJogo() {
        return historicoJogo;
    }

    public void setHistoricoJogo(List<Jogo> historicoJogo) {
        this.historicoJogo = historicoJogo;
    }

    public List<Conquista> getConquistas() {
        return conquistas;
    }

    public void setConquistas(List<Conquista> conquistas) {
        this.conquistas = conquistas;
    }

    

}
