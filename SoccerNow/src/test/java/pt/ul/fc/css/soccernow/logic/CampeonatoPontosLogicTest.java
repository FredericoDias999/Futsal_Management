// NO ESTATISTICA FALTA adiconar que quando um golo é marcado deve ser atualizado os golos da
// equipaCasa/fora
// arbitro certificado em cada jogo, min 8 equipas
// cancelar um jogo num campeonato
package pt.ul.fc.css.soccernow.logic;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import pt.ul.fc.css.soccernow.dto.CampeonatoPontosDto;
import pt.ul.fc.css.soccernow.dto.EquipaDto;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class CampeonatoPontosLogicTest {

  @Autowired private MockMvc mockMvc;

  @Autowired private ObjectMapper objectMapper;

  private List<Long> createEquipas(int count) throws Exception {
    List<Long> equipaIds = new ArrayList<>();

    for (int i = 1; i <= count; i++) {
      EquipaDto equipaDto = new EquipaDto();
      equipaDto.setNome("Equipa " + i);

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

      EquipaDto created = objectMapper.readValue(response, EquipaDto.class);
      equipaIds.add(created.getId());
    }

    return equipaIds;
  }

  @Test
  void shouldFailToCreateCampeonatoWithLessThan8Equipas() throws Exception {
    List<Long> equipaIds = createEquipas(8); // create all 8

    CampeonatoPontosDto dto = new CampeonatoPontosDto();
    dto.setNome("Campeonato Inválido");
    dto.setEquipasIds(equipaIds.subList(0, 7)); // only 7

    mockMvc
        .perform(
            post("/api/campeonatoPontos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
        .andExpect(status().isBadRequest())
        .andExpect(content().string(containsString("Campeonato deve ter pelo menos 8 equipas.")));
  }

  @Test
  void shouldCreateCampeonatoWithExactly8Equipas() throws Exception {
    List<Long> equipaIds = createEquipas(8); // create 8

    CampeonatoPontosDto dto = new CampeonatoPontosDto();
    dto.setNome("Campeonato Válido");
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
}
