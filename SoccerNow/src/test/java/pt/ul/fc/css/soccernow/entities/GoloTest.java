package pt.ul.fc.css.soccernow.entities;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class GoloTest {

  @Test
  void testGoloCreationAndFields() {
    Jogador jogador = new Jogador();
    jogador.setNome("Lionel Messi");
    jogador.setPosition(false);

    Golo golo = new Golo();
    golo.setMinuteScored(45);
    golo.setJogador(jogador);

    assertEquals(45, golo.getMinuteScored(), "Minute scored should be 45");
    assertEquals("Lionel Messi", golo.getJogador().getNome(), "Golo should be linked to Messi");
  }
}
