package pt.ul.fc.css.soccernow.entities;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class Jogo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate date;

    private boolean isAmigavel;

    @OneToOne
    @JoinColumn(name = "equipa_casa_id", referencedColumnName = "id")
    private Titular equipaCasa;

    @OneToOne
    @JoinColumn(name = "equipa_fora_id", referencedColumnName = "id")
    private Titular equipaFora;

    @ManyToOne
    @JoinColumn(name = "arbitro_principal_id")
    private Arbitro arbitroPrincipal;

    @ManyToMany
    @JoinTable(
            name = "jogo_arbitros",
            joinColumns = @JoinColumn(name = "jogo_id"),
            inverseJoinColumns = @JoinColumn(name = "arbitro_id")
    )
    private List<Arbitro> arbitros;

    @OneToOne(mappedBy = "jogo")
    private Estatisticas estatisticas;

    protected Jogo() {
        this.arbitros = new ArrayList<>();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public Titular getEquipaCasa() { return equipaCasa; }
    public void setEquipaCasa(Titular equipaCasa) { this.equipaCasa = equipaCasa; }

    public Titular getEquipaFora() { return equipaFora; }
    public void setEquipaFora(Titular equipaFora) { this.equipaFora = equipaFora;
    }

    public Arbitro getArbitroPrincipal() { return arbitroPrincipal;}
    public void setArbitroPrincipal(Arbitro arbitroPrincipal) {
        this.arbitroPrincipal = arbitroPrincipal;
    }

    public List<Arbitro> getArbitros() { return arbitros; }
    public void setArbitros(List<Arbitro> arbitros) { this.arbitros = arbitros; }
    public Estatisticas getEstatisticas() { return estatisticas; }
    public void setEstatisticas(Estatisticas estatisticas) { this.estatisticas = estatisticas; }

    public void addArbitro(Arbitro arbitro) {arbitros.add(arbitro);}

    public boolean isAmigavel() {
        return isAmigavel;
    }

    public void setAmigavel(boolean amigavel) {
        isAmigavel = amigavel;
    }
}
