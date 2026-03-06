package pt.ul.fc.css.soccernow.entities;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class JogadorTest {

  @Test
  void testJogadorCreationAndFields() {
    Jogador jogador = new Jogador();
    jogador.setNome("Cristiano Ronaldo");
    jogador.setPosition(false);

    assertEquals("Cristiano Ronaldo", jogador.getNome(), "Nome should be Cristiano Ronaldo");
    assertFalse(jogador.getPosition(), "Posicao should be false");
  }
}
