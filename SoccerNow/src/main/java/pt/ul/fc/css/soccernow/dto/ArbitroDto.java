package pt.ul.fc.css.soccernow.dto;

import pt.ul.fc.css.soccernow.entities.Arbitro;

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

  public static ArbitroDto fromEntity(Arbitro arbitro) {
    ArbitroDto dto = new ArbitroDto();
    dto.setId(arbitro.getId());
    dto.setNome(arbitro.getNome());
    dto.setCertificado(arbitro.isCertificado());
    return dto;
  }

  public Arbitro toEntity() {
    Arbitro arbitro = new Arbitro();
    arbitro.setId(this.id);
    arbitro.setNome(this.nome);
    arbitro.setCertificado(this.certificado);
    return arbitro;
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
