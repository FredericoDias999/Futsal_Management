package pt.ul.fc.css.soccernow.entities;

import jakarta.persistence.*;

@Entity
public class Cartao {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private CartaoTipo cartaoTipo;

    @ManyToOne
    @JoinColumn(name = "jogador_id")
    private Jogador jogador;

    @ManyToOne()
    @JoinColumn(name = "estatisticas_id")
    private Estatisticas estatisticas;

    public Cartao() { // Construtor vazio exigido pelo JPA
    }

    @Enumerated(EnumType.STRING)
    public CartaoTipo getCartaoTipo() {
        return cartaoTipo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCartaoTipo(CartaoTipo cartaoTipo) {
        this.cartaoTipo = cartaoTipo;
    }

    public Jogador getJogador() {
        return jogador;
    }

    public void setJogador(Jogador jogador) {
        this.jogador = jogador;
    }

    public Estatisticas getEstatisticas() {
        return estatisticas;
    }

    public void setEstatisticas(Estatisticas estatisticas) {
        this.estatisticas = estatisticas;
    }
}
