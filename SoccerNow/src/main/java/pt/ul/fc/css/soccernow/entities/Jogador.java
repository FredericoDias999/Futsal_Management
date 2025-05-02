package pt.ul.fc.css.soccernow.entities;
import jakarta.persistence.*;

@Entity
public class Jogador extends Utilizador{

    boolean is_Gk;
    
    public Jogador(String nome, boolean is_Gk) {
        super(nome);
        this.is_Gk = is_Gk;
    }

    public Jogador() {}
    

    public boolean getPosition() {
        return is_Gk;
    }

    public void setPosition(boolean is_Gk) {
        this.is_Gk = is_Gk;
    }
}
