package pt.ul.fc.di.css.javafxexample.models;

public enum Campo {
  CAMPO_A,
  CAMPO_B,
  CAMPO_C,
  CAMPO_D;


  @Override
  public String toString() {
    return switch (this) {
      case CAMPO_A -> "Campo A";
      case CAMPO_B -> "Campo B";
      case CAMPO_C -> "Campo C";
      case CAMPO_D -> "Campo D";
    };
  }

}