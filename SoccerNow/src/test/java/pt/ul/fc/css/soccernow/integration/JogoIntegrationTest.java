package pt.ul.fc.css.soccernow.integration;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.LocalDate;
import java.util.Collections;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import pt.ul.fc.css.soccernow.dto.JogoDto;
import pt.ul.fc.css.soccernow.entities.Campo;
import pt.ul.fc.css.soccernow.entities.Turno;
import pt.ul.fc.css.soccernow.repositories.ArbitroRepository;
import pt.ul.fc.css.soccernow.repositories.EquipaRepository;
import pt.ul.fc.css.soccernow.repositories.JogoRepository;
import pt.ul.fc.css.soccernow.repositories.TitularRepository;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class JogoIntegrationTest {

  @Autowired private MockMvc mockMvc;
  @Autowired private ObjectMapper objectMapper;
  @Autowired private JogoRepository jogoRepository;
  @Autowired private TitularRepository titularRepository;
  @Autowired private ArbitroRepository arbitroRepository;
  @Autowired private EquipaRepository equipaRepository;

  @Test
  void testGetAllJogos() throws Exception {
    mockMvc
        .perform(get("/api/jogos"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))))
        .andExpect(jsonPath("$[0].amigavel").value(false));
  }

  @Test
  void testGetJogoById() throws Exception {
    Long jogoId = jogoRepository.findAll().get(0).getId();

    mockMvc
        .perform(get("/api/jogos/" + jogoId))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value(jogoId));
  }

  @Test
  @DirtiesContext
  void testPostJogo() throws Exception {
    Long titularCasaId =
        titularRepository.findAll().stream()
            .filter(t -> t.getEquipa().getNome().equals("Benfica"))
            .findFirst()
            .orElseThrow()
            .getId();

    Long titularForaId =
        titularRepository.findAll().stream()
            .filter(t -> t.getEquipa().getNome().equals("Sporting"))
            .findFirst()
            .orElseThrow()
            .getId();

    Long arbitroId = arbitroRepository.findAll().get(0).getId();

    JogoDto jogo = new JogoDto();
    jogo.setDate(LocalDate.now().plusDays(1));
    jogo.setAmigavel(true);
    jogo.setCampo(Campo.CAMPO_B);
    jogo.setTurno(Turno.DIA);
    jogo.setConcluido(false);
    jogo.setTitularCasaId(titularCasaId);
    jogo.setTitularForaId(titularForaId);
    jogo.setArbitroPrincipalId(arbitroId);
    jogo.setArbitrosIds(Collections.singletonList(arbitroId));
    mockMvc
        .perform(
            post("/api/jogos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(jogo)))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.amigavel").value(true));
  }

  @Test
  @DirtiesContext
  void testPutJogo() throws Exception {
    Long jogoId = jogoRepository.findAll().get(0).getId();

    Long titularCasaId =
        titularRepository.findAll().stream()
            .filter(t -> t.getEquipa().getNome().equals("Benfica"))
            .findFirst()
            .orElseThrow()
            .getId();

    Long titularForaId =
        titularRepository.findAll().stream()
            .filter(t -> t.getEquipa().getNome().equals("Sporting"))
            .findFirst()
            .orElseThrow()
            .getId();

    Long arbitroId = arbitroRepository.findAll().get(0).getId();

    JogoDto updateDto = new JogoDto();
    updateDto.setId(jogoId);
    updateDto.setDate(LocalDate.now());
    updateDto.setAmigavel(true);
    updateDto.setTitularCasaId(titularCasaId);
    updateDto.setTitularForaId(titularForaId);
    updateDto.setArbitroPrincipalId(arbitroId);
    updateDto.setArbitrosIds(Collections.singletonList(arbitroId));

    mockMvc
        .perform(
            put("/api/jogos/" + jogoId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updateDto)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.amigavel").value(true));
  }

  @Test
  @DirtiesContext
  void testDeleteJogoInUse() throws Exception {
    Long jogoId = jogoRepository.findAll().get(0).getId();

    mockMvc
        .perform(delete("/api/jogos/" + jogoId))
        .andExpect(status().isConflict())
        .andExpect(
            jsonPath("$.error").value("Cannot delete Jogo because it is used in a Campeonato"));
  }
}
