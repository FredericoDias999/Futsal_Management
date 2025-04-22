package pt.ul.fc.css.soccernow;

import pt.ul.fc.css.soccernow.Interfaces.U_Utilizador;

public class Utilizador implements U_Utilizador{
    
    int pkId;

    String nome;

    String interacao;

    public Utilizador(String nome, String interacao) {
        this.nome = nome;
        this.interacao = interacao;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getInteracao() {
        return interacao;
    }

    public void setInteracao(String interacao) {
        this.interacao = interacao;
    }

    public int getPkId() {
        return pkId;
    }

    
}
