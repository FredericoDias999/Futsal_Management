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
import pt.ul.fc.css.soccernow.entities.Utilizador;
import pt.ul.fc.css.soccernow.repositories.UtilizadorRepository;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class UtilizadorIntegrationTest {

  @Autowired private MockMvc mockMvc;
  @Autowired private UtilizadorRepository utilizadorRepository;

  @Test
  void testGetUtilizadorById() throws Exception {
    Utilizador utilizador = utilizadorRepository.save(new Utilizador("Neymar Jr"));

    mockMvc
        .perform(get("/api/utilizadores/utilizadores/" + utilizador.getId()))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.nome").value("Neymar Jr"));
  }

  @Test
  void testGetAllUtilizadores() throws Exception {
    utilizadorRepository.save(new Utilizador("Kylian Mbappé"));

    mockMvc
        .perform(get("/api/utilizadores/utilizadores"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.[*].nome", hasItem("Kylian Mbappé")));
  }

  @Test
  @DirtiesContext
  void testPostUtilizador() throws Exception {
    String json =
        """
        {
          "nome": "Cristiano Ronaldo"
        }
        """;

    mockMvc
        .perform(
            post("/api/utilizadores/utilizador")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.nome").value("Cristiano Ronaldo"));
  }

  @Test
  @DirtiesContext
  void testPutUtilizador() throws Exception {
    Utilizador utilizador = utilizadorRepository.save(new Utilizador("Bruno Fernandes"));

    String json =
        """
        {
          "id": %d,
          "nome": "Bruno F."
        }
        """
            .formatted(utilizador.getId());

    mockMvc
        .perform(
            put("/api/utilizadores/utilizadores/" + utilizador.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.nome").value("Bruno F."));
  }

  @Test
  @DirtiesContext
  void testDeleteUtilizador() throws Exception {
    Utilizador utilizador = utilizadorRepository.save(new Utilizador("João Félix"));

    mockMvc
        .perform(delete("/api/utilizadores/utilizadores/" + utilizador.getId()))
        .andExpect(status().isOk());

    // Since we now use soft deletes, assert that it's marked deleted
    assert utilizadorRepository.findById(utilizador.getId()).isEmpty();
  }
}
