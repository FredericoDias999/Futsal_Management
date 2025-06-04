package pt.ul.fc.di.css.javafxexample.models;

public enum Turno {
  DIA,
  TARDE,
  NOITE;

  @Override
  public String toString() {
    return switch (this) {
      case DIA -> "Turno da Manhã";
      case TARDE -> "Turno da Tarde";
      case NOITE -> "Turno da Noite";
    };
  }
}
