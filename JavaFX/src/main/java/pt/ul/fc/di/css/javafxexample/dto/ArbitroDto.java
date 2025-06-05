package pt.ul.fc.di.css.javafxexample.dto;

public class ArbitroDto extends UtilizadorDto {
  private Long id;
  private String nome;
  private boolean certificado;

  public ArbitroDto() {}

  // Getters and setters
  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public boolean isCertificado() {
    return certificado;
  }

  public void setCertificado(boolean certificado) {
    this.certificado = certificado;
  }
}
