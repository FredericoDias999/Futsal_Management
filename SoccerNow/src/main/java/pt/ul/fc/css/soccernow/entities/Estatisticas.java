package pt.ul.fc.css.soccernow.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Estatisticas {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @OneToOne
  @JoinColumn(name = "jogo_id")
  private Jogo jogo;

  @OneToMany(mappedBy = "estatisticas", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Golo> golos;

  @OneToMany(mappedBy = "estatisticas", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Cartao> cartoes;

  @OneToOne
  @JoinColumn(name = "vencedor_id")
  private Titular vencedor;

  private int golosCasa;
  private int golosFora;

  public Estatisticas() {
    this.cartoes = new ArrayList<>();
    this.golos = new ArrayList<>();
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public Jogo getJogo() {
    return jogo;
  }

  public void setJogo(Jogo jogo) {
    this.jogo = jogo;
  }

  public List<Golo> getGolos() {
    return golos;
  }

  public void setGolos(List<Golo> golos) {
    this.golos = golos;
  }

  public List<Cartao> getCartoes() {
    return cartoes;
  }

  public void setCartoes(List<Cartao> cartoes) {
    this.cartoes = cartoes;
  }

  public boolean addCartao(Cartao cartao) {
    return cartoes.add(cartao);
  }

  public Titular getVencedor() {
    return vencedor;
  }

  public void setVencedor(Titular vencedor) {
    this.vencedor = vencedor;
  }

  public int getGolosCasa() {
    return golosCasa;
  }

  public void setGolosCasa(int golosCasa) {
    this.golosCasa = golosCasa;
  }

  public int getGolosFora() {
    return golosFora;
  }

  public void setGolosFora(int golosFora) {
    this.golosFora = golosFora;
  }
}
