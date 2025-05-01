package pt.ul.fc.css.soccernow;

public class Arbitro extends Utilizador{
    boolean has_certificado;
    
    public Arbitro(String nome, String interacao, boolean has_certificado) {
        super(nome, interacao);
        this.has_certificado = has_certificado;
    }

    public boolean isHas_certificado() {
        return has_certificado;
    }

    public void setHas_certificado(boolean has_certificado) {
        this.has_certificado = has_certificado;
    }
}
