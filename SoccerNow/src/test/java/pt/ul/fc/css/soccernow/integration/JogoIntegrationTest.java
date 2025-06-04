package pt.ul.fc.css.soccernow.integration;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import pt.ul.fc.css.soccernow.dto.JogoDto;
import pt.ul.fc.css.soccernow.entities.*;
import pt.ul.fc.css.soccernow.mappers.ArbitroMapper;
import pt.ul.fc.css.soccernow.mappers.JogoMapper;
import pt.ul.fc.css.soccernow.mappers.TitularMapper;
import pt.ul.fc.css.soccernow.repositories.*;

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
  @Transactional
  @DirtiesContext
  void testPostJogo() throws Exception {
    Titular titularCasa =
        titularRepository.findAll().stream()
            .filter(t -> t.getNome().equals("Benfica titular"))
            .findFirst()
            .orElseThrow();

    Titular titularFora =
        titularRepository.findAll().stream()
            .filter(t -> t.getNome().equals("Sporting titular"))
            .findFirst()
            .orElseThrow();

    Arbitro arbitro = arbitroRepository.findAll().get(0);

    JogoDto jogoDto = new JogoDto();
    jogoDto.setDate(LocalDateTime.now().plusDays(1));
    jogoDto.setAmigavel(true);
    jogoDto.setCampo(Campo.CAMPO_B);
    jogoDto.setTurno(Turno.DIA);
    jogoDto.setConcluido(false);
    jogoDto.setTitularCasa(TitularMapper.toDto(titularCasa));
    jogoDto.setTitularFora(TitularMapper.toDto(titularFora));
    jogoDto.setArbitroPrincipal(ArbitroMapper.toDto(arbitro));
    jogoDto.setArbitros(Collections.singletonList(ArbitroMapper.toDto(arbitro)));
    mockMvc
        .perform(
            post("/api/jogos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(jogoDto)))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.amigavel").value(true))
        .andExpect(jsonPath("$.campo").value("CAMPO_B"))
        .andExpect(jsonPath("$.turno").value("DIA"))
        .andExpect(jsonPath("$.concluido").value(false))
        .andExpect(jsonPath("$.titularCasa.nome").value("Benfica titular"))
        .andExpect(jsonPath("$.titularFora.nome").value("Sporting titular"))
        .andExpect(jsonPath("$.arbitroPrincipal.nome").value("João Arbitro"))
        .andExpect(jsonPath("$.arbitros[0].nome").value("João Arbitro"));
    // .andExpect(jsonPath("$.estatisticas"))
  }

  @Test
  @Transactional
  @DirtiesContext
  void testPutJogo() throws Exception {
    Jogo jogo = jogoRepository.findAll().get(0);

    /*Titular titularCasa =
        titularRepository.findAll().stream()
            .filter(t -> t.getNome().equals("Benfica titular"))
            .findFirst()
            .orElseThrow();

    Titular titularFora =
        titularRepository.findAll().stream()
            .filter(t -> t.getNome().equals("Sporting titular"))
            .findFirst()
            .orElseThrow();

    Arbitro arbitro = arbitroRepository.findAll().get(0);*/

    JogoDto jogoDto = JogoMapper.toDto(jogo);
    // jogoDto.setDate(LocalDate.now());
    jogoDto.setAmigavel(true);
    /*    jogoDto.setTitularCasa(TitularMapper.toDto(titularCasa));
    jogoDto.setTitularFora(TitularMapper.toDto(titularFora));
    jogoDto.setArbitroPrincipal(ArbitroMapper.toDto(arbitro));
    jogoDto.setArbitros(Collections.singletonList(ArbitroMapper.toDto(arbitro)));*/

    mockMvc
        .perform(
            put("/api/jogos/" + jogoDto.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(jogoDto)))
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
