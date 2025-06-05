package pt.ul.fc.di.css.javafxexample.models;

public enum Turno {
  DIA,
  TARDE,
  NOITE;

  @Override
    public String toString() {
        return name().substring(0, 1) + name().substring(1).toLowerCase();
    }
}
