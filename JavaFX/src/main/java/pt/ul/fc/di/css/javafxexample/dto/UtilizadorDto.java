package pt.ul.fc.di.css.javafxexample.dto;

public class UtilizadorDto {

  private Long id;

  private String nome;

  private boolean deleted;

  public UtilizadorDto(Long id, String nome) {
    this.id = id;
    this.nome = nome;
  }

  public UtilizadorDto() {}

  public String getNome() {
    return nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public Long getId() {
    return id;
  }

  public void setId(Long id) {
    this.id = id;
  }

  public boolean isDeleted() {
    return deleted;
  }

  public void setDeleted(boolean deleted) {
    this.deleted = deleted;
  }

  @Override
  public String toString() {
      return this.nome;  // ou o campo que representa o nome da equipa
  }
}
