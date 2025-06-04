package pt.ul.fc.css.soccernow.integration;

import static org.hamcrest.Matchers.hasItems;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;

import pt.ul.fc.css.soccernow.dto.JogadorDto;
import pt.ul.fc.css.soccernow.repositories.JogadorRepository;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class JogadorIntegrationTest {

  @Autowired private MockMvc mockMvc;
  @Autowired private ObjectMapper objectMapper;
  @Autowired private JogadorRepository jogadorRepository;

  @Test
  void testGetAllJogadores() throws Exception {
    mockMvc
        .perform(get("/api/jogadores"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.[*].nome", hasItems("Pedro GK", "Carlos Jogador1", "Rui Jogador2")));
  }

  @Test
  void testGetJogadorById() throws Exception {
    mockMvc
        .perform(get("/api/jogadores/3"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.nome").value("Carlos Jogador1"))
        .andExpect(jsonPath("$.position").value(false));
  }

  @Test
  void testGetJogadorByIdNotFound() throws Exception {
    mockMvc.perform(get("/api/jogadores/10")).andExpect(status().isNotFound());
  }

  @Test
  @DirtiesContext
  void testPostJogador() throws Exception {
    JogadorDto jogadorDto = new JogadorDto();
    jogadorDto.setNome("Cristiano Ronaldo");
    jogadorDto.setNif("987654321");
    jogadorDto.setPosition(false);

    mockMvc
        .perform(
            post("/api/jogadores")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(jogadorDto)))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.nome").value("Cristiano Ronaldo"))
        .andExpect(jsonPath("$.position").value(false))
        .andExpect((jsonPath("$.deleted").value(false)));
  }

  @Test
  @DirtiesContext
  void testPutJogador() throws Exception {

    Long jogadorId = jogadorRepository.findAll().get(0).getId();

    JogadorDto updateDto = new JogadorDto();
    updateDto.setId(jogadorId);
    updateDto.setNome("Artur");
    updateDto.setPosition(true);

    mockMvc
        .perform(
            put("/api/jogadores/" + jogadorId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updateDto)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.position").value(true))
        .andExpect(jsonPath("$.nome").value("Artur"))
        .andExpect((jsonPath("$.deleted").value(false)));
  }

  @Test
  @DirtiesContext
  void testDeleteJogador() throws Exception {
    mockMvc.perform(get("/api/jogadores/4")).andExpect(status().isOk());

    mockMvc.perform(delete("/api/jogadores/4")).andExpect(status().isNoContent());

    mockMvc.perform(get("/api/jogadores/4")).andExpect(status().isNotFound());
  }
}
