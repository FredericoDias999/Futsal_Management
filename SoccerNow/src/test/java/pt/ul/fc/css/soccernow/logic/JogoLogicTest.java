package pt.ul.fc.css.soccernow.logic;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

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
import org.springframework.transaction.annotation.Transactional;
import pt.ul.fc.css.soccernow.dto.JogoDto;
import pt.ul.fc.css.soccernow.entities.Arbitro;
import pt.ul.fc.css.soccernow.entities.Campo;
import pt.ul.fc.css.soccernow.entities.Titular;
import pt.ul.fc.css.soccernow.entities.Turno;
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
    jogoDto.setDate(LocalDate.now()); // same as existing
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
    jogoDto.setDate(LocalDate.now().plusDays(1));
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
}
