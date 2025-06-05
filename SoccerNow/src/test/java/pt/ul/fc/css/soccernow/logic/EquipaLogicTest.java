package pt.ul.fc.css.soccernow.logic;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import pt.ul.fc.css.soccernow.dto.EquipaDto;
import pt.ul.fc.css.soccernow.dto.JogadorDto;
import pt.ul.fc.css.soccernow.dto.TitularDto;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class EquipaLogicTest {

  @Autowired private MockMvc mockMvc;
  @Autowired private ObjectMapper objectMapper;

  @Test
  @DirtiesContext
  void testManageEquipaWithJogadores() throws Exception {
    // Step 1: Create 6 jogadores (1 GK + 5 field players)
    JogadorDto gkA = new JogadorDto();
    gkA.setNome("gkA");
    gkA.setPosition(true);
    JogadorDto jogadorA1 = new JogadorDto();
    jogadorA1.setNome("A1");
    jogadorA1.setPosition(false);
    JogadorDto jogadorA2 = new JogadorDto();
    jogadorA2.setNome("A2");
    jogadorA2.setPosition(false);
    JogadorDto jogadorA3 = new JogadorDto();
    jogadorA3.setNome("A3");
    jogadorA3.setPosition(false);
    JogadorDto jogadorA4 = new JogadorDto();
    jogadorA4.setNome("A4");
    jogadorA4.setPosition(false);
    JogadorDto jogadorA5 = new JogadorDto();
    jogadorA5.setNome("A5");
    jogadorA5.setPosition(false);

    List<JogadorDto> jogadorDtos =
        List.of(gkA, jogadorA1, jogadorA2, jogadorA3, jogadorA4, jogadorA5);
    List<Long> jogadorIds = new ArrayList<>();

    for (JogadorDto jogador : jogadorDtos) {
      String response =
          mockMvc
              .perform(
                  post("/api/jogadores")
                      .contentType(MediaType.APPLICATION_JSON)
                      .content(objectMapper.writeValueAsString(jogador)))
              .andExpect(status().isCreated())
              .andReturn()
              .getResponse()
              .getContentAsString();

      JsonNode json = objectMapper.readTree(response);
      long id = json.get("id").asLong();
      jogador.setId(id);
      jogadorIds.add(id);
    }

    // Step 2: Create equipa without jogadores
    EquipaDto equipaDto = new EquipaDto();
    equipaDto.setNome("Porto");

    String equipaResponse =
        mockMvc
            .perform(
                post("/api/equipas")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(equipaDto)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").exists())
            .andExpect(jsonPath("$.id").isNumber())
            .andExpect(jsonPath("$.nome", is("Porto")))
            .andExpect(jsonPath("$.jogadores").isArray())
            .andExpect(jsonPath("$.jogadores", hasSize(0)))
            .andExpect(jsonPath("$.conquistas").isArray())
            .andExpect(jsonPath("$.conquistas", hasSize(0)))
            .andExpect(jsonPath("$.equipaInicial").doesNotExist())
            .andReturn()
            .getResponse()
            .getContentAsString();

    Long equipaId = objectMapper.readTree(equipaResponse).get("id").asLong();

    // Step 3: Add 5 jogadores to the Equipa (including GK)
    for (int i = 0; i < 5; i++) {
      Long jogadorId = jogadorIds.get(i);
      mockMvc
          .perform(
              post("/api/equipas/" + equipaId + "/jogadores")
                  .contentType(MediaType.APPLICATION_JSON)
                  .content(objectMapper.writeValueAsString(jogadorId)))
          .andExpect(status().isOk())
          .andExpect(jsonPath("$.jogadores", hasSize(i + 1)));
    }

    // Step 4: Create valid TitularDto with 5 jogadores (including GK)

    TitularDto titularDto = new TitularDto();
    titularDto.setNome("Titular A");
    titularDto.setGk(gkA);
    titularDto.setJogadores(jogadorDtos.subList(0, 5));

    mockMvc
        .perform(
            put("/api/equipas/" + equipaId + "/titular")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(titularDto)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.equipaInicial.nome", is("Titular A")))
        .andExpect(jsonPath("$.equipaInicial.jogadores", hasSize(5)))
        .andExpect(jsonPath("$.equipaInicial.jogadores[0].nome", is("gkA")))
        .andExpect(jsonPath("$.equipaInicial.gk.nome", is("gkA")));
  }
}
