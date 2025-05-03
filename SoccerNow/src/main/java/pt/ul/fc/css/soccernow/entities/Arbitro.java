package pt.ul.fc.css.soccernow.entities;

import jakarta.persistence.*;

@Entity
public class Arbitro extends Utilizador{

    boolean has_certificado;
    
    public Arbitro(String nome, boolean has_certificado) {
        super(nome);
        this.has_certificado = has_certificado;
    }
    public Arbitro() {}

    public boolean isHas_certificado() {
        return has_certificado;
    }

    public void setHas_certificado(boolean has_certificado) {
        this.has_certificado = has_certificado;
    }
}
