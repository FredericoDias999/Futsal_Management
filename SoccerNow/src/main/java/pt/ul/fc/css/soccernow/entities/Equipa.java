package pt.ul.fc.css.soccernow.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import pt.ul.fc.css.soccernow.entities.Interfaces.IEquipa;

@Entity
public class Equipa implements IEquipa {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String nome;

  @ManyToMany
  @JoinTable(
      name = "equipa_jogador",
      joinColumns = @JoinColumn(name = "equipa_id"),
      inverseJoinColumns = @JoinColumn(name = "jogador_id"))
  private List<Jogador> jogadores = new ArrayList<>();

  @OneToOne(mappedBy = "equipa", cascade = CascadeType.ALL, orphanRemoval = true)
  private Titular equipaInicial;

  @OneToMany() private List<Jogo> historicoJogos = new ArrayList<>();

  @OneToMany(mappedBy = "equipa")
  private List<Conquista> conquistas = new ArrayList<>();

  public Equipa() {}

  public Equipa(String nome, List<Jogador> jogadores) {
    this.nome = nome;
    this.jogadores = jogadores;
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

  public Titular getEquipaInicial() {
    return equipaInicial;
  }

  public void setEquipaInicial(Titular equipaInicial) {
    this.equipaInicial = equipaInicial;
  }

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

  public void addJogador(Jogador jogador) {
    this.jogadores.add(jogador);
  }

  public void removeJogador(Jogador jogador) {
    this.jogadores.remove(jogador);
  }
}
