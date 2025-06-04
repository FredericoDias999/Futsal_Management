package pt.ul.fc.css.soccernow.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Jogo {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private LocalDateTime date;

  private boolean isAmigavel;

  @Enumerated(EnumType.STRING)
  private Turno turno;

  @Enumerated(EnumType.STRING)
  private Campo campo;

  private boolean concluido;

  /* @ManyToOne
  @JoinColumn(name = "equipa_id")
  private Equipa equipa;*/

  @OneToOne // (optional = false) ad later
  @JoinColumn(name = "titular_casa_id", referencedColumnName = "id")
  private Titular titularCasa;

  @OneToOne // (optional = false)
  @JoinColumn(name = "titular_fora_id", referencedColumnName = "id")
  private Titular titularFora;

  @ManyToOne
  @JoinColumn(name = "arbitro_principal_id")
  private Arbitro arbitroPrincipal;

  @ManyToMany
  @JoinTable(
      name = "jogo_arbitros",
      joinColumns = @JoinColumn(name = "jogo_id"),
      inverseJoinColumns = @JoinColumn(name = "arbitro_id"))
  private List<Arbitro> arbitros;

  @OneToOne(mappedBy = "jogo", cascade = CascadeType.ALL, orphanRemoval = true)
  private Estatisticas estatisticas;

  public Jogo() {
    this.arbitros = new ArrayList<>();
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public LocalDateTime getDate() {
    return date;
  }

  public void setDate(LocalDateTime date) {
    this.date = date;
  }

  public Titular getTitularCasa() {
    return titularCasa;
  }

  public void setTitularCasa(Titular titularCasa) {
    this.titularCasa = titularCasa;
  }

  public Titular getTitularFora() {
    return titularFora;
  }

  public void setTitularFora(Titular titularFora) {
    this.titularFora = titularFora;
  }

  public Arbitro getArbitroPrincipal() {
    return arbitroPrincipal;
  }

  public void setArbitroPrincipal(Arbitro arbitroPrincipal) {
    this.arbitroPrincipal = arbitroPrincipal;
  }

  public List<Arbitro> getArbitros() {
    return arbitros;
  }

  public void setArbitros(List<Arbitro> arbitros) {
    this.arbitros = arbitros;
  }

  public Estatisticas getEstatisticas() {
    return estatisticas;
  }

  public void setEstatisticas(Estatisticas estatisticas) {
    this.estatisticas = estatisticas;
  }

  public void addArbitro(Arbitro arbitro) {
    arbitros.add(arbitro);
  }

  public boolean isAmigavel() {
    return isAmigavel;
  }

  public void setAmigavel(boolean amigavel) {
    isAmigavel = amigavel;
  }

  /*public Equipa getEquipa() {
    return equipa;
  }

  public void setEquipa(Equipa equipa) {
    this.equipa = equipa;
  }*/

  public Turno getTurno() {
    return turno;
  }

  public void setTurno(Turno turno) {
    this.turno = turno;
  }

  public Campo getCampo() {
    return campo;
  }

  public void setCampo(Campo campo) {
    this.campo = campo;
  }

  public boolean isConcluido() {
    return concluido;
  }

  public void setConcluido(boolean concluido) {
    this.concluido = concluido;
  }
}
