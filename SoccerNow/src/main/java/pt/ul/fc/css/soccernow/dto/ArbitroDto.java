package pt.ul.fc.css.soccernow.dto;

public class ArbitroDto extends UtilizadorDto {
  private Long id;
  private String nome;
  private boolean certificado;

  public ArbitroDto() {}

  public ArbitroDto(Long id, String nome, boolean certificado) {
    this.id = id;
    this.nome = nome;
    this.certificado = certificado;
  }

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
