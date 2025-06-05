package pt.ul.fc.di.css.javafxexample.models;

public enum Campo {
  CAMPO_A,
  CAMPO_B,
  CAMPO_C,
  CAMPO_D;


  @Override
    public String toString() {
        return name().replace("_", " ").toLowerCase();
    }

}