package pt.ul.fc.di.css.javafxexample.dto;

public class JogadorDto extends UtilizadorDto {

  boolean is_Gk;

  public JogadorDto(Long id, String nome, boolean is_Gk) {
    super(id, nome);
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
