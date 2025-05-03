package pt.ul.fc.css.soccernow.dto;


public class JogadorDto extends UtilizadorDto{
     
    boolean is_Gk;
    
    public JogadorDto(String nome, boolean is_Gk) {
        super(nome);
        this.is_Gk = is_Gk;
    }

    public JogadorDto() {}
    

    public boolean getPosition() {
        return is_Gk;
    }

    public void setPosition(boolean is_Gk) {
        this.is_Gk = is_Gk;
    }
}
