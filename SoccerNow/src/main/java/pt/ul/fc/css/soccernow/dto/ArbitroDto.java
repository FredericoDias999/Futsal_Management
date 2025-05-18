package pt.ul.fc.css.soccernow.dto;

public class ArbitroDto extends UtilizadorDto {

  boolean certificado;

  public ArbitroDto(String nome, boolean certificado) {
    super(nome);
    this.certificado = certificado;
  }

  public ArbitroDto() {}

  public boolean isCertificado() {
    return certificado;
  }

  public void setCertificado(boolean certificado) {
    this.certificado = certificado;
  }
}
