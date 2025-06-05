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
public class CampeonatoPontosFilterTest {

  @Autowired private MockMvc mockMvc;

  @Test
  void testFiltrarPorNome() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.get("/api/campeonatoPontos/filtrar/nome").param("nome", "Liga"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].nome").value("Liga"));
  }

  @Test
  void testFiltrarPorEquipa() throws Exception {
    mockMvc
        .perform(
            MockMvcRequestBuilders.get("/api/campeonatoPontos/filtrar/equipa")
                .param("equipa", "Benfica"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].nome").value("Liga"));
  }

  @Test
  void testFiltrarPorJogosRealizados() throws Exception {
    // Only one game in the data.sql — should match
    mockMvc
        .perform(
            MockMvcRequestBuilders.get("/api/campeonatoPontos/filtrar/jogos-realizados")
                .param("num", "1"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].nome").value("Liga"));
  }

  @Test
  void testFiltrarPorJogosPorRealizar() throws Exception {
    // Assuming 2 games total and only 1 completed
    mockMvc
        .perform(
            MockMvcRequestBuilders.get("/api/campeonatoPontos/filtrar/jogos-por-realizar")
                .param("num", "0"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].nome").value("Liga"));
  }
}
