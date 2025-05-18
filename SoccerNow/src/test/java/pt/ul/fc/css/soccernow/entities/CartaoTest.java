package pt.ul.fc.css.soccernow.entities;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CartaoTest {

  @Test
  void testCartaoCreationAndFields() {
    Jogador jogador = new Jogador();
    jogador.setNome("Lionel Messi");
    jogador.setPosition(true);

    Estatisticas estatisticas = new Estatisticas();
    Cartao cartao = new Cartao();
    cartao.setCartaoTipo(CartaoTipo.AMARELO);
    cartao.setJogador(jogador);
    cartao.setEstatisticas(estatisticas);

    assertEquals(CartaoTipo.AMARELO, cartao.getCartaoTipo(), "Cartao tipo should be AMARELO");
    assertEquals(jogador, cartao.getJogador(), "Jogador errado");
    assertEquals(estatisticas, cartao.getEstatisticas(), "Estatisticas erradas");
  }
}
