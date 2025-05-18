package pt.ul.fc.css.soccernow.entities;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import org.junit.jupiter.api.Test;

class TitularTest {

  @Test
  void testTitularCreationAndFields() {
    Equipa equipa = new Equipa();
    equipa.setNome("SL Benfica");

    Jogador guardaRedes = new Jogador();
    guardaRedes.setNome("Odisseas Vlachodimos");

    Titular titular = new Titular();
    titular.setEquipa(equipa);
    titular.setGk(guardaRedes);
    titular.setJogadores(new ArrayList<>());

    assertEquals(equipa, titular.getEquipa(), "Equipa should be SL Benfica");
    assertEquals(guardaRedes, titular.getGk(), "GuardaRedes should be Odisseas Vlachodimos");
    assertTrue(titular.getJogadores().isEmpty(), "Jogadores list should be empty initially");
  }

  @Test
  void testAddJogador() {
    Equipa equipa = new Equipa();
    equipa.setNome("Real Madrid");

    Jogador guardaRedes = new Jogador();
    guardaRedes.setNome("Thibaut Courtois");

    Jogador jogador1 = new Jogador();
    jogador1.setPosition(false);

    Titular titular = new Titular();
    titular.setEquipa(equipa);
    titular.setGk(guardaRedes);
    titular.setJogadores(new ArrayList<>());

    titular.addJogador(jogador1);

    assertEquals(1, titular.getJogadores().size(), "Jogadores list should contain 1 jogador");
    assertEquals(jogador1, titular.getJogadores().get(0), "First jogador should be Karim Benzema");
  }

  @Test
  void testAddMoreThanFourJogadores() {
    Equipa equipa = new Equipa();
    equipa.setNome("Barcelona");

    Jogador guardaRedes = new Jogador();
    guardaRedes.setNome("Marc-André ter Stegen");

    Jogador jogador1 = new Jogador();
    jogador1.setNome("Lionel Messi");
    jogador1.setPosition(false);

    Jogador jogador2 = new Jogador();
    jogador2.setNome("Antoine Griezmann");
    jogador2.setPosition(false);

    Jogador jogador3 = new Jogador();
    jogador3.setNome("Frenkie de Jong");
    jogador3.setPosition(false);

    Jogador jogador4 = new Jogador();
    jogador4.setNome("Sergio Busquets");
    jogador4.setPosition(false);

    Jogador jogador5 = new Jogador();
    jogador5.setNome("Gerard Pique");
    jogador5.setPosition(true);

    Titular titular = new Titular();
    titular.setEquipa(equipa);
    titular.setGk(guardaRedes);

    assertTrue(titular.addJogador(jogador1));
    assertTrue(titular.addJogador(jogador2));
    assertTrue(titular.addJogador(jogador3));
    assertTrue(titular.addJogador(jogador4));
    assertFalse(titular.addJogador(jogador5));

    assertEquals(4, titular.getJogadores().size(), "Só devem existir 4 jogadores");
    assertFalse(titular.getJogadores().contains(jogador5), "Gerard Pique não deve ser adicionado");
  }
}
