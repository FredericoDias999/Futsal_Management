package pt.ul.fc.css.soccernow.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import pt.ul.fc.css.soccernow.entities.Interfaces.IEquipa;

@Entity
public class Equipa implements IEquipa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pkId;


    private String nome;

    @ManyToMany
    @JoinTable(
        name = "equipa_jogador",
        joinColumns = @JoinColumn(name = "equipa_id"),
        inverseJoinColumns = @JoinColumn(name = "jogador_id")
    )
    private List<Jogador> jogadores = new ArrayList<>();



    @OneToOne(cascade = CascadeType.ALL)
    private Titular equipaInicial;

    /*
    @OneToMany(mappedBy = "equipa", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Jogo> historicoJogos;

    @OneToMany(mappedBy = "equipa", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Conquista> conquistas;
    */
    public Equipa() {}

    public Equipa(String nome, List<Jogador> jogadores) {
        this.nome = nome;
        this.jogadores = jogadores;
    }

    public Long getPkId() {
        return pkId;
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

    public Titular getEquipaInicial() {
        return equipaInicial;
    }

    public void setEquipaInicial(Titular equipaInicial) {
        this.equipaInicial = equipaInicial;
    }

    /*
    public List<Jogo> getHistoricoJogos() {
        return historicoJogos;
    }

    public void setHistoricoJogos(List<Jogo> historicoJogos) {
        this.historicoJogos = historicoJogos;
    }

    public List<Conquista> getConquistas() {
        return conquistas;
    }

    public void setConquistas(List<Conquista> conquistas) {
        this.conquistas = conquistas;
    }
    */
}
