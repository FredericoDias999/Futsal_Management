package pt.ul.fc.css.soccernow.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Titular {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String nome;

  @ManyToMany
  @JoinTable(
      name = "titular_jogadores",
      joinColumns = @JoinColumn(name = "titular_id"),
      inverseJoinColumns = @JoinColumn(name = "jogador_id"))
  private List<Jogador> jogadores;

  @OneToOne
  @JoinColumn(name = "id_Equipa")
  private Equipa equipa;

  @OneToOne private Jogador gk;

  public Titular() {
    this.jogadores = new ArrayList<>();
  }

  public Titular(List<Jogador> jogadores, Jogador gk) {
    this.jogadores = jogadores;
    this.gk = gk;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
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

  public Jogador getGk() {
    return gk;
  }

  public void setGk(Jogador gk) {
    this.gk = gk;
  }

  public Equipa getEquipa() {
    return equipa;
  }

  public void setEquipa(Equipa equipa) {
    this.equipa = equipa;
  }

  public boolean addJogador(Jogador jogador) {
    if (jogadores.size() < 4) return jogadores.add(jogador);
    else return false;
  }
}
