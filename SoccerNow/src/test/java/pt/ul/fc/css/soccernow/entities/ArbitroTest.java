package pt.ul.fc.css.soccernow.entities;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ArbitroTest {

  @Test
  void testArbitroCreationAndFields() {
    Arbitro arbitro = new Arbitro();
    arbitro.setNome("Pedro Proença");
    arbitro.setCertificado(true);

    assertEquals("Pedro Proença", arbitro.getNome(), "Nome should be Pedro Proença");
    assertTrue(arbitro.isCertificado(), "Arbitro should be certificated");
  }
}
