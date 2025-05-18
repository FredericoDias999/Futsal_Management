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
import org.springframework.test.web.servlet.MockMvc;
import pt.ul.fc.css.soccernow.dto.JogoDto;
import pt.ul.fc.css.soccernow.entities.Arbitro;
import pt.ul.fc.css.soccernow.entities.Equipa;
import pt.ul.fc.css.soccernow.entities.Jogo;
import pt.ul.fc.css.soccernow.repositories.ArbitroRepository;
import pt.ul.fc.css.soccernow.repositories.EquipaRepository;
import pt.ul.fc.css.soccernow.repositories.JogoRepository;

@SpringBootTest
@AutoConfigureMockMvc
public class JogoIntegrationTest {

  @Autowired private MockMvc mockMvc;
  @Autowired private ObjectMapper objectMapper;
  @Autowired private JogoRepository jogoRepository;

  @Autowired private EquipaRepository equipaRepository;

  @Autowired private ArbitroRepository arbitroRepository;

  @Test
  void testPostJogo() throws Exception {
    Equipa equipaCasa = IntegrationTestUtils.createTestEquipa("Benfica");
    equipaRepository.save(equipaCasa);
    Equipa equipaFora = IntegrationTestUtils.createTestEquipa("Sporting");
    equipaRepository.save(equipaFora);
    Arbitro arbitro = IntegrationTestUtils.createTestArbitro("Joao");
    arbitroRepository.save(arbitro);

    JogoDto jogo = new JogoDto();
    jogo.setDate(LocalDate.now());
    jogo.setAmigavel(true);
    jogo.setEquipaCasaId(equipaCasa.getId());
    jogo.setEquipaForaId(equipaFora.getId());
    jogo.setArbitroPrincipalId(arbitro.getId());
    jogo.setArbitrosIds(Collections.singletonList(arbitro.getId()));

    String json = objectMapper.writeValueAsString(jogo);

    mockMvc
        .perform(post("/api/jogos").contentType(MediaType.APPLICATION_JSON).content(json))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.amigavel").value(true));

    assert jogoRepository.findAll().stream().anyMatch(j -> j.isAmigavel());
  }

  @Test
  void testGetAllJogos() throws Exception {
    Jogo jogo = IntegrationTestUtils.createTestJogo();
    jogoRepository.save(jogo);

    mockMvc
        .perform(get("/api/jogos"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$[*].id", hasItem(jogo.getId().intValue())));
  }

  @Test
  void testGetJogoById() throws Exception {
    Jogo jogo = IntegrationTestUtils.createTestJogo();
    jogoRepository.save(jogo);

    mockMvc
        .perform(get("/api/jogos/" + jogo.getId()))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.id").value(jogo.getId()));
  }

  @Test
  void testPutJogo() throws Exception {
    Equipa equipaCasa = IntegrationTestUtils.createTestEquipa("Benfica");
    equipaRepository.save(equipaCasa);
    Equipa equipaFora = IntegrationTestUtils.createTestEquipa("Sporting");
    equipaRepository.save(equipaFora);
    Arbitro arbitro = IntegrationTestUtils.createTestArbitro("Joao");
    arbitroRepository.save(arbitro);

    Jogo jogo = IntegrationTestUtils.createTestJogo();
    jogo.setAmigavel(false);
    jogoRepository.save(jogo);

    JogoDto updateDto = new JogoDto();
    updateDto.setId(jogo.getId());
    updateDto.setDate(jogo.getDate());
    updateDto.setAmigavel(true);
    updateDto.setEquipaCasaId(equipaCasa.getId());
    updateDto.setEquipaForaId(equipaFora.getId());
    updateDto.setArbitroPrincipalId(arbitro.getId());
    updateDto.setArbitrosIds(Collections.singletonList(arbitro.getId()));

    String json = objectMapper.writeValueAsString(updateDto);

    mockMvc
        .perform(
            put("/api/jogos/" + jogo.getId()).contentType(MediaType.APPLICATION_JSON).content(json))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.amigavel").value(true));
  }

  @Test
  void testDeleteJogo() throws Exception {
    Jogo jogo = IntegrationTestUtils.createTestJogo();
    jogoRepository.save(jogo);

    mockMvc.perform(delete("/api/jogos/" + jogo.getId())).andExpect(status().isNoContent());

    assert jogoRepository.findById(jogo.getId()).isEmpty();
  }
}
