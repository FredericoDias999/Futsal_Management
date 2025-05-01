package pt.ul.fc.css.soccernow;

import java.util.List;

public class Utilizador_Handler {

    private List<Utilizador> u;

    private List<Arbitro> a;
    
    private List<Jogador> j;

    public void registarUtilizador(String nome, String interacao){
        Utilizador user = new Utilizador(nome, interacao);
        if (verificarUtilizador(user)) {
            u.add(user);

            if (interacao.compareTo("arbitro") == 0) {
                Arbitro arbitro = new Arbitro(nome, interacao, false);
                a.add(arbitro);
            }
            else if (interacao.compareTo("jogador") == 0) {
                Jogador jogador = new Jogador(nome, interacao, false);
                j.add(jogador);
            }
        } else {
            System.out.println("Parametros incorretos de registo de utilizador!");
        }
    }

    public boolean verificarUtilizador(Utilizador u) {
        if (!u.interacao.equals("arbitro") && !u.interacao.equals("jogador")) {
            return false;
        }
        if (u.nome.isEmpty() || u.nome.matches("[A-Za-z]+")) {
            return false;
        }
        return true;
    }

    public String removeUtilizador(Utilizador user){
        if (searchUtilizador(user.getPkId()) != null) {
            u.remove(user);
            return "User removed";
        }
        return "User not found!";  
    }

    public Utilizador searchUtilizador(int pkid){
        try {
            return u.get(pkid);
        } catch (IndexOutOfBoundsException e) {
            return null;
        }
    }
}
