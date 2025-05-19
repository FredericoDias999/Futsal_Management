package pt.ul.fc.css.soccernow.integration;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import pt.ul.fc.css.soccernow.repositories.JogadorRepository;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class JogadorIntegrationTest {

  @Autowired private MockMvc mockMvc;

  @Autowired private JogadorRepository jogadorRepository;

  @Test
  void testGetJogadorById() throws Exception {
    mockMvc
        .perform(get("/api/utilizadores/jogadores/3"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.nome").value("Carlos Jogador1"))
        .andExpect(jsonPath("$.position").value(false));
  }

  @Test
  void testGetAllJogadores() throws Exception {
    mockMvc
        .perform(get("/api/utilizadores/jogadores"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.[*].nome", hasItems("Pedro GK", "Carlos Jogador1", "Rui Jogador2")));
  }

  @Test
  @DirtiesContext
  void testPostJogador() throws Exception {
    String jogadorJson =
        """
        {
          "nome": "Cristiano Ronaldo",
          "position": false
        }
        """;

    mockMvc
        .perform(
            post("/api/utilizadores/jogador")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jogadorJson))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.nome").value("Cristiano Ronaldo"))
        .andExpect(jsonPath("$.position").value(false));
  }

  @Test
  @DirtiesContext
  void testPutJogador() throws Exception {}

  @Test
  @DirtiesContext
  void testDeleteJogador() throws Exception {
    mockMvc.perform(delete("/api/utilizadores/jogadores/4")).andExpect(status().isOk());

    assert jogadorRepository.findById(4L).isEmpty();
  }
}
