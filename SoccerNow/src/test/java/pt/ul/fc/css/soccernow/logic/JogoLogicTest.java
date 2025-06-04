package pt.ul.fc.css.soccernow.logic;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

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
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.transaction.annotation.Transactional;
import pt.ul.fc.css.soccernow.dto.CartaoDto;
import pt.ul.fc.css.soccernow.dto.GoloDto;
import pt.ul.fc.css.soccernow.dto.JogoDto;
import pt.ul.fc.css.soccernow.entities.*;
import pt.ul.fc.css.soccernow.mappers.ArbitroMapper;
import pt.ul.fc.css.soccernow.mappers.TitularMapper;
import pt.ul.fc.css.soccernow.repositories.ArbitroRepository;
import pt.ul.fc.css.soccernow.repositories.TitularRepository;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class JogoLogicTest {

  @Autowired private MockMvc mockMvc;
  @Autowired private ObjectMapper objectMapper;

  @Autowired TitularRepository titularRepository;
  @Autowired ArbitroRepository arbitroRepository;

  @Test
  @Transactional
  @DirtiesContext
  void testDuplicateCampoTurnoDateShouldFail() throws Exception {
    Titular titularCasa = titularRepository.findByNome("Benfica titular");
    Titular titularFora = titularRepository.findByNome("Sporting titular");
    Arbitro arbitro = arbitroRepository.findAll().get(0);

    JogoDto jogoDto = new JogoDto();
    jogoDto.setDate(LocalDateTime.now()); // same as existing
    jogoDto.setAmigavel(true);
    jogoDto.setCampo(Campo.CAMPO_A); // same
    jogoDto.setTurno(Turno.DIA); // same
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
        .andExpect(status().isBadRequest()); // or .isConflict() depending on how you handle it
  }

  @Test
  @Transactional
  @DirtiesContext
  void testSameTitularesShouldFail() throws Exception {
    Titular titular = titularRepository.findByNome("Benfica titular");
    Arbitro arbitro = arbitroRepository.findAll().get(0);

    JogoDto jogoDto = new JogoDto();
    jogoDto.setDate(LocalDateTime.now().plusDays(1));
    jogoDto.setAmigavel(true);
    jogoDto.setCampo(Campo.CAMPO_B);
    jogoDto.setTurno(Turno.NOITE);
    jogoDto.setConcluido(false);
    jogoDto.setTitularCasa(TitularMapper.toDto(titular));
    jogoDto.setTitularFora(TitularMapper.toDto(titular)); // same titular
    jogoDto.setArbitroPrincipal(ArbitroMapper.toDto(arbitro));
    jogoDto.setArbitros(Collections.singletonList(ArbitroMapper.toDto(arbitro)));

    mockMvc
        .perform(
            post("/api/jogos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(jogoDto)))
        .andExpect(status().isBadRequest());
  }

  @Test
  @Transactional
  @DirtiesContext
  void testEstatisticasLifecycle() throws Exception {
    // 1. Setup entities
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
    Jogador jogador = titularCasa.getJogadores().get(0); // any jogador

    // 2. Create jogo
    JogoDto jogoDto = new JogoDto();
    jogoDto.setDate(LocalDateTime.now().plusDays(2));
    jogoDto.setAmigavel(false);
    jogoDto.setCampo(Campo.CAMPO_A);
    jogoDto.setTurno(Turno.NOITE);
    jogoDto.setConcluido(false);
    jogoDto.setTitularCasa(TitularMapper.toDto(titularCasa));
    jogoDto.setTitularFora(TitularMapper.toDto(titularFora));
    jogoDto.setArbitroPrincipal(ArbitroMapper.toDto(arbitro));
    jogoDto.setArbitros(Collections.singletonList(ArbitroMapper.toDto(arbitro)));

    MvcResult result =
        mockMvc
            .perform(
                post("/api/jogos")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(jogoDto)))
            .andExpect(status().isCreated())
            .andReturn();

    JogoDto createdJogo =
        objectMapper.readValue(result.getResponse().getContentAsString(), JogoDto.class);
    Long jogoId = createdJogo.getId();

    // 3. Fetch Estatisticas - should be empty
    mockMvc
        .perform(get("/api/jogos/" + jogoId + "/estatisticas"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.golos").isEmpty())
        .andExpect(jsonPath("$.cartoes").isEmpty());

    // 4. Add Golo
    GoloDto goloDto = new GoloDto();
    goloDto.setJogadorId(jogador.getId());
    goloDto.setMinuteScored(15);
    goloDto.setEquipaTipo(EquipaTipo.CASA);

    mockMvc
        .perform(
            post("/api/jogos/" + jogoId + "/golos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(goloDto)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.golos.length()").value(1))
        .andExpect(jsonPath("$.golos[0].minuteScored").value(15))
        .andExpect(jsonPath("$.golos[0].jogadorId").value(jogador.getId()));

    // 5. Add Cartao
    CartaoDto cartaoDto = new CartaoDto();
    cartaoDto.setJogadorId(jogador.getId());
    cartaoDto.setArbitroId(arbitro.getId());
    cartaoDto.setCartaoTipo(CartaoTipo.AMARELO);

    mockMvc
        .perform(
            post("/api/jogos/" + jogoId + "/cartoes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(cartaoDto)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.cartoes.length()").value(1));

    // 6. Fetch Estatisticas again
    mockMvc
        .perform(get("/api/jogos/" + jogoId + "/estatisticas"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.golos[0].minuteScored").value(15))
        .andExpect(jsonPath("$.cartoes[0].cartaoTipo").value("AMARELO"))
        .andExpect(jsonPath("$.cartoes[0].arbitroId").value(arbitro.getId()))
        .andExpect(jsonPath("$.cartoes[0].jogadorId").value(jogador.getId()))
        .andExpect(jsonPath("$.golosCasa").value(1))
        .andExpect(jsonPath("$.golosFora").value(0));
  }

  @Test
  @Transactional
  @DirtiesContext
  void testUpdateJogoResultShouldSetConcluidoAndResultado() throws Exception {
    // 1. Setup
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

    // 2. Create jogo
    JogoDto jogoDto = new JogoDto();
    jogoDto.setDate(LocalDateTime.now().plusDays(3));
    jogoDto.setAmigavel(false);
    jogoDto.setCampo(Campo.CAMPO_C);
    jogoDto.setTurno(Turno.TARDE);
    jogoDto.setConcluido(false);
    jogoDto.setTitularCasa(TitularMapper.toDto(titularCasa));
    jogoDto.setTitularFora(TitularMapper.toDto(titularFora));
    jogoDto.setArbitroPrincipal(ArbitroMapper.toDto(arbitro));
    jogoDto.setArbitros(Collections.singletonList(ArbitroMapper.toDto(arbitro)));

    MvcResult createResult =
        mockMvc
            .perform(
                post("/api/jogos")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(jogoDto)))
            .andExpect(status().isCreated())
            .andReturn();

    JogoDto createdJogo =
        objectMapper.readValue(createResult.getResponse().getContentAsString(), JogoDto.class);
    Long jogoId = createdJogo.getId();

    // 3. Call update result endpoint
    ResultadoJogo resultado = ResultadoJogo.VITORIA_CASA;

    mockMvc
        .perform(
            post("/api/jogos/" + jogoId + "/resultado/" + resultado)
                .contentType(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.resultado").value("VITORIA_CASA"));

    // 4. Validate jogo is marked as concluded
    mockMvc
        .perform(get("/api/jogos/" + jogoId))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.concluido").value(true));
  }
}
