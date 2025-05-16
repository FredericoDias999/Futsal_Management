package pt.ul.fc.css.soccernow.dto;

public class ArbitroDto extends UtilizadorDto{
   
    boolean has_certificado;
    
    public ArbitroDto(String nome, boolean has_certificado) {
        super(nome);
        this.has_certificado = has_certificado;
    }
    public ArbitroDto() {}

    public boolean isHas_certificado() {
        return has_certificado;
    }

    public void setHas_certificado(boolean has_certificado) {
        this.has_certificado = has_certificado;
    }
}

