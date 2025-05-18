package pt.ul.fc.css.soccernow.entities;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class EquipaTest {

  @Test
  void testEquipaCreationAndFields() {
    Jogador ronaldo = new Jogador();
    ronaldo.setNome("Ronaldo");
    ronaldo.setPosition(false);

    Jogador messi = new Jogador();
    messi.setNome("Messi");
    messi.setPosition(false);

    List<Jogador> jogadorList = new ArrayList<>();
    jogadorList.add(ronaldo);
    jogadorList.add(messi);

    Equipa equipa = new Equipa();
    equipa.setNome("FC Porto");
    equipa.setJogadores(jogadorList);

    assertEquals("FC Porto", equipa.getNome(), "Nome should be FC Porto");
    assertEquals(jogadorList, equipa.getJogadores(), "Jogadores should be messi and ronaldo");
  }
}
