package pt.ul.fc.css.soccernow.integration;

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
import org.springframework.transaction.annotation.Transactional;
import pt.ul.fc.css.soccernow.dto.CampeonatoPontosDto;
import pt.ul.fc.css.soccernow.dto.EquipaDto;
import pt.ul.fc.css.soccernow.dto.PontuacaoDto;
import pt.ul.fc.css.soccernow.entities.CampeonatoPontos;
import pt.ul.fc.css.soccernow.entities.Equipa;
import pt.ul.fc.css.soccernow.repositories.CampeonatoPontosRepository;
import pt.ul.fc.css.soccernow.repositories.EquipaRepository;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class CampeonatoPontosIntegrationTest {

  @Autowired private MockMvc mockMvc;
  @Autowired private ObjectMapper objectMapper;
  @Autowired private CampeonatoPontosRepository campeonatoPontosRepository;
  @Autowired private EquipaRepository equipaRepository;

  @Test
  void testGetAllCampeonatosPontos() throws Exception {
    mockMvc
        .perform(get("/api/campeonatoPontos"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$", hasSize(greaterThanOrEqualTo(1))));
  }

  @Test
  void testGetCampeonatoPontosById() throws Exception {
    Long id =
        campeonatoPontosRepository.findAll().stream()
            .filter(c -> c instanceof CampeonatoPontos)
            .map(CampeonatoPontos.class::cast)
            .findFirst()
            .orElseThrow()
            .getId();

    mockMvc
        .perform(get("/api/campeonatoPontos/" + id))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value(id));
  }

  @Test
  @DirtiesContext
  void testCreateCampeonatoPontos() throws Exception {
    List<Equipa> equipas = equipaRepository.findAll();

    List<EquipaDto> equipaDtos =
        equipas.stream()
            .map(
                e -> {
                  EquipaDto dto = new EquipaDto();
                  dto.setId(e.getId());
                  dto.setNome(e.getNome());
                  dto.setJogadores(new ArrayList<>());
                  return dto;
                })
            .collect(Collectors.toList());

    CampeonatoPontosDto dto = new CampeonatoPontosDto();
    dto.setNome("Taça");
    dto.setEquipasIds(List.of(equipas.get(0).getId(), equipas.get(1).getId()));
    dto.setPontuacoes(
        List.of(
            new PontuacaoDto(equipas.get(0).getId(), 30),
            new PontuacaoDto(equipas.get(1).getId(), 25)));

    mockMvc
        .perform(
            post("/api/campeonatoPontos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.pontuacoes", hasSize(2)))
        .andExpect(jsonPath("$.nome").value("Taça"))
        .andExpect(jsonPath("$.equipasIds", hasSize(2)));
  }

  @Test
  @DirtiesContext
  @Transactional
  void testUpdateCampeonatoPontos() throws Exception {
    CampeonatoPontos campeonato =
        campeonatoPontosRepository.findAll().stream()
            .filter(c -> c instanceof CampeonatoPontos)
            .map(CampeonatoPontos.class::cast)
            .findFirst()
            .orElseThrow();

    List<Long> equipaIds = campeonato.getEquipas().stream().map(Equipa::getId).toList();

    CampeonatoPontosDto dto = new CampeonatoPontosDto();
    dto.setId(campeonato.getId());
    dto.setEquipasIds(equipaIds);
    dto.setPontuacoes(
        List.of(new PontuacaoDto(equipaIds.get(0), 50), new PontuacaoDto(equipaIds.get(1), 40)));

    mockMvc
        .perform(
            put("/api/campeonatoPontos/" + dto.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.pontuacoes", hasSize(2)))
        .andExpect(jsonPath("$.pontuacoes[0].pontos", anyOf(is(50), is(40))))
        .andExpect(jsonPath("$.pontuacoes[1].pontos", anyOf(is(50), is(40))));
  }

  @Test
  @DirtiesContext
  void testDeleteCampeonatoPontos() throws Exception {
    CampeonatoPontos campeonato =
        campeonatoPontosRepository.findAll().stream()
            .filter(c -> c instanceof CampeonatoPontos)
            .map(CampeonatoPontos.class::cast)
            .findFirst()
            .orElseThrow();

    mockMvc
        .perform(delete("/api/campeonatoPontos/" + campeonato.getId()))
        .andExpect(status().isNoContent());

    mockMvc
        .perform(get("/api/campeonatoPontos/" + campeonato.getId()))
        .andExpect(status().isNotFound());
  }
}
