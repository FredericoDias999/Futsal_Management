package pt.ul.fc.css.soccernow.filter;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class ArbitroFilterTest {

  @Autowired private MockMvc mockMvc;

  @Test
  public void testFiltrarPorNome() throws Exception {
    mockMvc
        .perform(get("/api/arbitros/filtrar/nome").param("nome", "João"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.length()").value(1))
        .andExpect(jsonPath("$[0].nome").value("João Arbitro"));
  }

  @Test
  public void testFiltrarPorJogosOficiados() throws Exception {
    mockMvc
        .perform(get("/api/arbitros/filtrar/jogos").param("numJogos", "1"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.length()").value(1))
        .andExpect(jsonPath("$[0].nome").value("João Arbitro"));
  }

  /*  @Test
  public void testFiltrarPorJogos_maiorQueExistente() throws Exception {
    mockMvc
        .perform(get("/api/arbitros/filtrar/jogos").param("numJogos", "2"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.length()").value(0));
  }*/

  @Test
  public void testFiltrarPorCartoesMostrados() throws Exception {
    mockMvc
        .perform(get("/api/arbitros/filtrar/cartoes").param("numCartoes", "2"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.length()").value(1))
        .andExpect(jsonPath("$[0].nome").value("João Arbitro"));
  }

  /*  @Test
  public void testFiltrarPorCartoes_maiorQueExistente() throws Exception {
    mockMvc
        .perform(get("/api/arbitros/filtrar/cartoes").param("numCartoes", "3"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.length()").value(0));
  }*/
}
