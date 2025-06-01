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
public class JogoFilterTest {

  @Autowired private MockMvc mockMvc;

  @Test
  void testFiltrarJogosRealizados() throws Exception {
    mockMvc
        .perform(MockMvcRequestBuilders.get("/api/jogos/filtrar/realizados"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.length()").value(1));
  }

  @Test
  void testFiltrarJogosPorRealizar() throws Exception {
    mockMvc
        .perform(MockMvcRequestBuilders.get("/api/jogos/filtrar/por-realizar"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.length()").value(0));
  }

  @Test
  void testFiltrarPorGolos() throws Exception {
    mockMvc
        .perform(MockMvcRequestBuilders.get("/api/jogos/filtrar/golos").param("numGolos", "3"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].estatisticas.golosCasa").value(2))
        .andExpect(jsonPath("$[0].estatisticas.golosFora").value(1));
  }

  @Test
  void testFiltrarPorCampo() throws Exception {
    mockMvc
        .perform(MockMvcRequestBuilders.get("/api/jogos/filtrar/campo").param("campo", "CAMPO_A"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].campo").value("CAMPO_A"));
  }

  @Test
  void testFiltrarPorTurno() throws Exception {
    mockMvc
        .perform(MockMvcRequestBuilders.get("/api/jogos/filtrar/turno").param("turno", "DIA"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[0].turno").value("DIA"));
  }
}
