package pt.ul.fc.css.soccernow.integration;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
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
public class UtilizadorIntegrationTest {

  @Autowired private MockMvc mockMvc;

  @Test
  void testGetUtilizadorById() throws Exception {

    mockMvc
        .perform(get("/api/utilizadores/3"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.nome").value("Carlos Jogador1"));
  }

  @Test
  void testGetUtilizadorByIdNotFound() throws Exception {

    mockMvc.perform(get("/api/utilizadores/10")).andExpect(status().isNotFound());
  }

  @Test
  void testGetAllUtilizadores() throws Exception {

    mockMvc
        .perform(get("/api/utilizadores"))
        .andExpect(status().isOk())
        .andExpect(
            jsonPath(
                "$.[*].nome",
                hasItems("Carlos Jogador1", "Rui Jogador2", "João Arbitro", "Pedro GK")));
  }
}
