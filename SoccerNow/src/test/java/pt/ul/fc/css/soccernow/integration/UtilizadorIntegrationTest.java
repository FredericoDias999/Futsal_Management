package pt.ul.fc.css.soccernow.integration;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import pt.ul.fc.css.soccernow.entities.Utilizador;
import pt.ul.fc.css.soccernow.repositories.UtilizadorRepository;

@SpringBootTest
@AutoConfigureMockMvc
public class UtilizadorIntegrationTest {

  @Autowired private MockMvc mockMvc;
  @Autowired private ObjectMapper objectMapper;
  @Autowired private UtilizadorRepository utilizadorRepository;

  @Test
  void testPostUtilizador() throws Exception {
    Utilizador utilizador = new Utilizador("Cristiano Ronaldo");

    String utilizadorJson = objectMapper.writeValueAsString(utilizador);

    mockMvc
        .perform(
            post("/api/utilizadores/utilizador")
                .contentType(MediaType.APPLICATION_JSON)
                .content(utilizadorJson))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.nome").value("Cristiano Ronaldo"));

    assert utilizadorRepository.findAll().stream()
        .anyMatch(u -> u.getNome().equals("Cristiano Ronaldo"));
  }

  @Test
  void testGetAllUtilizadores() throws Exception {
    Utilizador utilizador = IntegrationTestUtils.createTestUtilizador("Kylian Mbappé");
    utilizadorRepository.save(utilizador);

    mockMvc
        .perform(get("/api/utilizadores/utilizadores"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.[*].nome", hasItem("Kylian Mbappé")));
  }

  @Test
  void testGetUtilizadorById() throws Exception {
    Utilizador utilizador = IntegrationTestUtils.createTestUtilizador("Neymar Jr");
    utilizadorRepository.save(utilizador);

    mockMvc
        .perform(get("/api/utilizadores/utilizadores/" + utilizador.getId()))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.nome").value("Neymar Jr"));
  }

  @Test
  void testPutUtilizador() throws Exception {
    Utilizador utilizador = IntegrationTestUtils.createTestUtilizador("Bruno Fernandes");
    utilizadorRepository.save(utilizador);
    utilizador.setNome("Bruno F."); // simulate update

    String updatedJson = objectMapper.writeValueAsString(utilizador);

    mockMvc
        .perform(
            put("/api/utilizadores/utilizadores/" + utilizador.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(updatedJson))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.nome").value("Bruno F."));
  }

  @Test
  void testDeleteUtilizador() throws Exception {
    Utilizador utilizador = IntegrationTestUtils.createTestUtilizador("João Félix");
    utilizadorRepository.save(utilizador);

    mockMvc
        .perform(delete("/api/utilizadores/utilizadores/" + utilizador.getId()))
        .andExpect(status().isOk());

    assert utilizadorRepository.findById(utilizador.getId()).isEmpty();
  }
}
