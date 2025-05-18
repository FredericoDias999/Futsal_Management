package pt.ul.fc.css.soccernow.entities.Interfaces;

import java.util.List;
import pt.ul.fc.css.soccernow.entities.Jogador;
// import pt.ul.fc.css.soccernow.entities.Jogo;
// import pt.ul.fc.css.soccernow.entities.Conquista;
import pt.ul.fc.css.soccernow.entities.Titular;

public interface IEquipa {

  Long getId();

  String getNome();

  void setNome(String nome);

  List<Jogador> getJogadores();

  void setJogadores(List<Jogador> jogadores);

  Titular getEquipaInicial();

  void setEquipaInicial(Titular equipaInicial);

  /*
  List<Jogo> getHistoricoJogos();
  void setHistoricoJogos(List<Jogo> historicoJogos);


  List<Conquista> getConquistas();
  void setConquistas(List<Conquista> conquistas);
  */
}
