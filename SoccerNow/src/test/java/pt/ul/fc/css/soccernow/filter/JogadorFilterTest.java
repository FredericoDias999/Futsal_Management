package pt.ul.fc.css.soccernow.filter;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class JogadorFilterTest {
  @Autowired private MockMvc mockMvc;

  @Test
  void testFiltrarPorNome() throws Exception {
    mockMvc
        .perform(MockMvcRequestBuilders.get("/api/jogadores/filtrar/nome").param("nome", "Carlos"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].nome").value("Carlos Jogador1"));
  }

  @Test
  void testFiltrarPorPosicaoGkTrue() throws Exception {
    mockMvc
        .perform(MockMvcRequestBuilders.get("/api/jogadores/filtrar/posicao").param("isGk", "true"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].nome").value("Pedro GK"));
  }

  @Test
  void testFiltrarPorPosicaoGkFalse() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.get("/api/jogadores/filtrar/posicao").param("isGk", "false"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].nome").value("Carlos Jogador1"))
        .andExpect(jsonPath("$[1].nome").value("Rui Jogador2"));
  }

  @Test
  void testFiltrarPorGolos() throws Exception {
    // Carlos Jogador1 scored 2 goals
    mockMvc
        .perform(MockMvcRequestBuilders.get("/api/jogadores/filtrar/golos").param("numGolos", "2"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].nome").value("Carlos Jogador1"));
  }

  @Test
  void testFiltrarPorCartoes() throws Exception {
    // Rui Jogador2 has 1 red card
    mockMvc
        .perform(
            MockMvcRequestBuilders.get("/api/jogadores/filtrar/cartoes").param("numCartoes", "1"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].nome").value("Carlos Jogador1"))
        .andExpect(jsonPath("$[1].nome").value("Rui Jogador2"));
  }

  @Test
  void testFiltrarPorJogos() throws Exception {
    mockMvc
        .perform(MockMvcRequestBuilders.get("/api/jogadores/filtrar/jogos").param("numJogos", "1"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[?(@.nome == 'Carlos Jogador1')]").exists())
        .andExpect(jsonPath("$[?(@.nome == 'Rui Jogador2')]").exists());
  }
}
