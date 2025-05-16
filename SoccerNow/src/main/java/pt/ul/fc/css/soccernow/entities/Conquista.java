/*
package pt.ul.fc.css.soccernow.entities;

import jakarta.persistence.*;

@Entity
public class Conquista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pkId;

    @Enumerated(EnumType.STRING)
    private PosicaoPodio posicao;

    @ManyToOne
    @JoinColumn(name = "campeonato_id", nullable = false)
    private Campeonato campeonato;

    // Construtores
    public Conquista() {}

    public Conquista(PosicaoPodio posicao, Campeonato campeonato) {
        this.posicao = posicao;
        this.campeonato = campeonato;
    }

    // Getters e Setters
    public Long getId() {
        return pkId;
    }

    public PosicaoPodio getPosicao() {
        return posicao;
    }

    public void setPosicao(PosicaoPodio posicao) {
        this.posicao = posicao;
    }

    public Campeonato getCampeonato() {
        return campeonato;
    }

    public void setCampeonato(Campeonato campeonato) {
        this.campeonato = campeonato;
    }

    public enum PosicaoPodio {
        PRIMEIRO,
        SEGUNDO,
        TERCEIRO
    }
}
*/
