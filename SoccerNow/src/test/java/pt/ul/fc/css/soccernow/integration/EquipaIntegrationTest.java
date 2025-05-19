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
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import pt.ul.fc.css.soccernow.dto.EquipaDto;
import pt.ul.fc.css.soccernow.repositories.EquipaRepository;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class EquipaIntegrationTest {

  @Autowired private MockMvc mockMvc;
  @Autowired private ObjectMapper objectMapper;
  @Autowired private EquipaRepository equipaRepository;

  @Test
  public void testGetAllEquipas() throws Exception {
    mockMvc
        .perform(get("/api/equipas"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(2))))
        .andExpect(jsonPath("$[*].nome", hasItems("Benfica", "Sporting")));
  }

  @Test
  public void testGetEquipaById() throws Exception {
    Long benficaId = equipaRepository.findByNome("Benfica").getId();

    mockMvc
        .perform(get("/api/equipas/equipa/" + benficaId))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id", is(benficaId.intValue())))
        .andExpect(jsonPath("$.nome", is("Benfica")));
  }

  @Test
  @DirtiesContext
  public void testCreateEquipa() throws Exception {
    EquipaDto newEquipa = new EquipaDto();
    newEquipa.setNome("Braga");

    mockMvc
        .perform(
            post("/api/equipas/equipa")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(newEquipa)))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.nome", is("Braga")));
  }

  @Test
  @DirtiesContext
  public void testUpdateEquipa() throws Exception {
    Long sportingId = equipaRepository.findByNome("Sporting").getId();

    EquipaDto updateDto = new EquipaDto();
    updateDto.setNome("Sporting CP");

    mockMvc
        .perform(
            put("/api/equipas/equipa/" + sportingId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updateDto)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id", is(sportingId.intValue())))
        .andExpect(jsonPath("$.nome", is("Sporting CP")));
  }

  @Test
  @DirtiesContext
  public void testDeleteEquipaWithJogoParticipationFails() throws Exception {
    Long sportingId = equipaRepository.findByNome("Sporting").getId();

    mockMvc
        .perform(delete("/api/equipas/equipa/" + sportingId))
        .andExpect(status().isBadRequest())
        .andExpect(content().string("This team has participated in games and cannot be deleted."));
  }
}
