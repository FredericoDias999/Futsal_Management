package pt.ul.fc.css.soccernow.entities;

import jakarta.persistence.*;
import pt.ul.fc.css.soccernow.entities.Interfaces.U_Utilizador;

@Entity
public class Utilizador implements U_Utilizador{
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pkId;

    @Column(nullable = false)
    String nome;

    public Utilizador(String nome) {
        this.nome = nome;
    }

    public Utilizador() {}

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Long getPkId() {
        return pkId;
    }

    
}
