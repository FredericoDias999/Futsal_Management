package pt.ul.fc.css.soccernow;

public class Jogador extends Utilizador{
    boolean is_Gk;
    
    public Jogador(String nome, String interacao, boolean is_Gk) {
        super(nome, interacao);
        this.is_Gk = is_Gk;
    }

    public boolean getPosition() {
        return is_Gk;
    }

    public void setPosition(boolean is_Gk) {
        this.is_Gk = is_Gk;
    }
}
