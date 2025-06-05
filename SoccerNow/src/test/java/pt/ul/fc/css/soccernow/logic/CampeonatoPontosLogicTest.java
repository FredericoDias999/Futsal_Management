package pt.ul.fc.css.soccernow.logic;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import pt.ul.fc.css.soccernow.dto.*;
import pt.ul.fc.css.soccernow.entities.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class CampeonatoPontosLogicTest {

  @Autowired private MockMvc mockMvc;

  @Autowired private ObjectMapper objectMapper;

  private ArbitroDto createArbitro(String nomePrefix, boolean certificado) throws Exception {
    ArbitroDto arbitroDto = new ArbitroDto();
    arbitroDto.setNome(nomePrefix);

    arbitroDto.setCertificado(certificado);
    String response =
        mockMvc
            .perform(
                post("/api/arbitros")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(arbitroDto)))
            .andExpect(status().isCreated())
            .andReturn()
            .getResponse()
            .getContentAsString();

    return objectMapper.readValue(response, ArbitroDto.class);
  }

  private List<JogadorDto> createNJogadores(String nomePrefix, int n) throws Exception {
    List<JogadorDto> jogadores = new ArrayList<>();

    for (int i = 0; i < n; i++) {

      JogadorDto jogadorDto = new JogadorDto();
      jogadorDto.setNome(nomePrefix + " " + i);
      // Make first jogador GK
      jogadorDto.setPosition(i == 0);
      String response =
          mockMvc
              .perform(
                  post("/api/jogadores")
                      .contentType(MediaType.APPLICATION_JSON)
                      .content(objectMapper.writeValueAsString(jogadorDto)))
              .andExpect(status().isCreated())
              .andReturn()
              .getResponse()
              .getContentAsString();

      JogadorDto created = objectMapper.readValue(response, JogadorDto.class);
      jogadores.add(created);
    }

    return jogadores;
  }

  private TitularDto createTitular(String nome) throws Exception {
    TitularDto titularDto = new TitularDto();
    titularDto.setNome(nome);

    List<JogadorDto> jogadores = createNJogadores(nome + " Jogador", 5);

    titularDto.setGk(jogadores.get(0));
    titularDto.setJogadores(jogadores);

    return titularDto;
  }

  private List<EquipaDto> createEquipas(int count) throws Exception {
    List<EquipaDto> equipaDtos = new ArrayList<>();

    for (int i = 1; i <= count; i++) {
      String equipaNome = "Equipa " + i;

      // Step 1: Create jogadores
      List<JogadorDto> jogadores = createNJogadores("Jogador " + i, 5);

      EquipaDto equipaDto = new EquipaDto();
      equipaDto.setNome(equipaNome);
      equipaDto.setJogadores(jogadores);

      // Step 2: Post Equipa
      String response =
          mockMvc
              .perform(
                  post("/api/equipas")
                      .contentType(MediaType.APPLICATION_JSON)
                      .content(objectMapper.writeValueAsString(equipaDto)))
              .andExpect(status().isCreated())
              .andReturn()
              .getResponse()
              .getContentAsString();

      EquipaDto createdEquipa = objectMapper.readValue(response, EquipaDto.class);
      // equipaDtos.add(createdEquipa);

      // Step 3: Create titular (which internally creates new jogadores + GK)
      TitularDto titular = createTitular("Titular " + i);

      // Step 4: Assign titular to Equipa via PUT
      mockMvc
          .perform(
              put("/api/equipas/" + createdEquipa.getId() + "/titular")
                  .contentType(MediaType.APPLICATION_JSON)
                  .content(objectMapper.writeValueAsString(titular)))
          .andExpect(status().isOk());

      // Step 5: Re-fetch updated equipa with titular
      String updatedResponse =
          mockMvc
              .perform(get("/api/equipas/" + createdEquipa.getId()))
              .andExpect(status().isOk())
              .andReturn()
              .getResponse()
              .getContentAsString();

      EquipaDto updatedEquipa = objectMapper.readValue(updatedResponse, EquipaDto.class);

      equipaDtos.add(updatedEquipa);
    }
    return equipaDtos;
  }

  @Test
  @DirtiesContext
  void shouldFailToCreateCampeonatoWithLessThan8Equipas() throws Exception {
    List<EquipaDto> equipaDtos = createEquipas(7);

    CampeonatoPontosDto dto = new CampeonatoPontosDto();
    dto.setNome("Campeonato Inválido");

    List<Long> equipaIds = equipaDtos.stream().map(EquipaDto::getId).collect(Collectors.toList());

    dto.setEquipasIds(equipaIds);

    mockMvc
        .perform(
            post("/api/campeonatoPontos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
        .andExpect(status().isBadRequest())
        .andExpect(content().string(containsString("Campeonato deve ter pelo menos 8 equipas.")));
  }

  @Test
  @DirtiesContext
  void shouldCreateCampeonatoWithExactly8Equipas() throws Exception {
    List<EquipaDto> equipaDtos = createEquipas(8);

    CampeonatoPontosDto dto = new CampeonatoPontosDto();
    dto.setNome("Campeonato Válido");

    List<Long> equipaIds = equipaDtos.stream().map(EquipaDto::getId).collect(Collectors.toList());

    dto.setEquipasIds(equipaIds);

    mockMvc
        .perform(
            post("/api/campeonatoPontos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.id").exists())
        .andExpect(jsonPath("$.nome").value("Campeonato Válido"))
        .andExpect(jsonPath("$.equipasIds.length()").value(8));
  }

  @Test
  void getJogosOfCampeonato() throws Exception {
    // Campeonato ID hardcoded to match inserted DB value (999 for "Liga")
    Long campeonatoId = 999L;

    mockMvc
        .perform(
            get("/api/campeonatoPontos/{campeonatoId}/jogos", campeonatoId)
                .contentType(MediaType.APPLICATION_JSON))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$", hasSize(1)))
        .andExpect(jsonPath("$[0].titularCasa.nome", is("Benfica titular")))
        .andExpect(jsonPath("$[0].titularFora.nome", is("Sporting titular")))
        .andExpect(jsonPath("$[0].concluido", is(true)))
        .andExpect(jsonPath("$[0].estatisticas.golosCasa", is(2)))
        .andExpect(jsonPath("$[0].estatisticas.golosFora", is(1)))
        .andExpect(jsonPath("$[0].estatisticas.resultado", is("VITORIA_CASA")));
  }

  @Test
  @DirtiesContext
  void CampeonatoTestRemoveGameAndCertificatedArbitro() throws Exception {
    // Step 1: Create 8 teams (assuming createEquipas does this and returns their IDs)
    List<EquipaDto> equipaDtos = createEquipas(8);

    // Step 2: Create Campeonato
    CampeonatoPontosDto campeonatoDto = new CampeonatoPontosDto();
    campeonatoDto.setNome("Campeonato Válido");

    List<Long> equipaIds = equipaDtos.stream().map(EquipaDto::getId).collect(Collectors.toList());

    campeonatoDto.setEquipasIds(equipaIds);

    String campeonatoJson =
        mockMvc
            .perform(
                post("/api/campeonatoPontos")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(campeonatoDto)))
            .andExpect(status().isCreated())
            .andReturn()
            .getResponse()
            .getContentAsString();

    CampeonatoPontosDto createdCampeonato =
        objectMapper.readValue(campeonatoJson, CampeonatoPontosDto.class);
    Long campeonatoId = createdCampeonato.getId();

    // Step 3: Create two titulares (one for each team)
    TitularDto titularCasa = equipaDtos.get(0).getEquipaInicial();
    TitularDto titularFora = equipaDtos.get(1).getEquipaInicial();

    // Step 4: Create and add one jogo with invalid arbitro
    JogoDto jogoDto = new JogoDto();

    jogoDto.setTitularCasa(titularCasa);
    jogoDto.setTitularFora(titularFora);
    jogoDto.setCampo(Campo.CAMPO_A);
    jogoDto.setTurno(Turno.DIA);
    jogoDto.setAmigavel(false);
    ArbitroDto arbitroDto = createArbitro("ArbitroCertificado", false);
    jogoDto.setArbitroPrincipal(arbitroDto);
    jogoDto.setArbitros(List.of(arbitroDto));

    mockMvc
        .perform(
            post("/api/campeonatoPontos/" + campeonatoId + "/jogos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(jogoDto)))
        .andExpect(status().isBadRequest());

    // Step 4: Create and add one jogo with valid arbitro
    arbitroDto = createArbitro("ArbitroCertificado", true);
    jogoDto.setArbitroPrincipal(arbitroDto);
    jogoDto.setArbitros(List.of(arbitroDto));

    String response =
        mockMvc
            .perform(
                post("/api/campeonatoPontos/" + campeonatoId + "/jogos")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(jogoDto)))
            .andExpect(status().isOk())
            .andReturn()
            .getResponse()
            .getContentAsString();

    createdCampeonato = objectMapper.readValue(response, CampeonatoPontosDto.class);

    Long jogoId = createdCampeonato.getJogosIds().get(0);
    // Step 5: Delete jogo before it's started (should succeed)
    mockMvc
        .perform(delete("/api/campeonatoPontos/" + campeonatoId + "/jogos/" + jogoId))
        .andExpect(status().isNoContent());

    // Step 6: Add a new jogo
    String jogoNovoResponse =
        mockMvc
            .perform(
                post("/api/campeonatoPontos/" + campeonatoId + "/jogos")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(jogoDto)))
            .andExpect(status().isOk())
            .andReturn()
            .getResponse()
            .getContentAsString();

    JogoDto jogoNovo = objectMapper.readValue(jogoNovoResponse, JogoDto.class);
    Long jogoNovoId = jogoNovo.getId();

    // Step 7: Add a golo to Jogo (starting the game)
    GoloDto goloDto = new GoloDto();
    goloDto.setMinuteScored(15);
    goloDto.setJogadorId(titularCasa.getJogadores().get(0).getId());
    goloDto.setEquipaTipo(EquipaTipo.CASA);

    mockMvc
        .perform(
            post("/api/jogos/" + jogoNovoId + "/golos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(goloDto)))
        .andExpect(status().isOk());

    // Step 8: Try deleting the started jogo (should fail)
    mockMvc
        .perform(delete("/api/campeonatoPontos/" + campeonatoId + "/jogos/" + jogoNovoId))
        .andExpect(status().isBadRequest());
  }
}
