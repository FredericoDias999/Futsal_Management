package pt.ul.fc.css.soccernow.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public abstract class Campeonato {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String nome;

  @OneToMany(mappedBy = "campeonato", cascade = CascadeType.ALL, orphanRemoval = true)
  private List<Conquista> conquistas = new ArrayList<>();

  @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
  @JoinTable(
      name = "campeonato_jogo",
      joinColumns = @JoinColumn(name = "campeonato_id"),
      inverseJoinColumns = @JoinColumn(name = "jogo_id"))
  private List<Jogo> jogos = new ArrayList<>();

  @ManyToMany
  @JoinTable(
      name = "campeonato_equipa",
      joinColumns = @JoinColumn(name = "campeonato_id"),
      inverseJoinColumns = @JoinColumn(name = "equipa_id"))
  private List<Equipa> equipas = new ArrayList<>();

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public List<Conquista> getConquistas() {
    return conquistas;
  }

  public void setConquistas(List<Conquista> conquistas) {
    this.conquistas = conquistas;
  }

  public List<Jogo> getJogos() {
    return jogos;
  }

  public void setJogos(List<Jogo> jogos) {
    this.jogos = jogos;
  }

  public List<Equipa> getEquipas() {
    return equipas;
  }

  public void setEquipas(List<Equipa> equipas) {
    this.equipas = equipas;
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }
}
