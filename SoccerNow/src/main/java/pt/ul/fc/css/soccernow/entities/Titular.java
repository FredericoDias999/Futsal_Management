package pt.ul.fc.css.soccernow.entities;



import jakarta.persistence.*;
import java.util.List;

@Entity
public class Titular {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pkId;

    @ManyToMany
    @JoinTable(
        name = "titular_jogadores",
        joinColumns = @JoinColumn(name = "titular_id"),
        inverseJoinColumns = @JoinColumn(name = "jogador_id")
    )
    private List<Jogador> titulares;

    @OneToOne
    private Jogador gk;

    public Titular() {}

    public Titular(List<Jogador> titulares, Jogador gk) {
        this.titulares = titulares;
        this.gk = gk;
    }

    public Long getPkId() {
        return pkId;
    }

    public List<Jogador> getTitulares() {
        return titulares;
    }

    public void setTitulares(List<Jogador> titulares) {
        this.titulares = titulares;
    }

    public Jogador getGk() {
        return gk;
    }

    public void setGk(Jogador gk) {
        this.gk = gk;
    }

}
