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
import pt.ul.fc.css.soccernow.dto.ArbitroDto;
import pt.ul.fc.css.soccernow.entities.Arbitro;
import pt.ul.fc.css.soccernow.repositories.ArbitroRepository;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class ArbitroIntegrationTest {

  @Autowired private MockMvc mockMvc;
  @Autowired private ObjectMapper objectMapper;
  @Autowired private ArbitroRepository arbitroRepository;

  @Test
  @DirtiesContext
  void testPostArbitro() throws Exception {
    String json =
        """
        {
          "nome": "Pedro Proença",
          "certificado": true
        }
        """;

    mockMvc
        .perform(post("/api/arbitros").contentType(MediaType.APPLICATION_JSON).content(json))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.nome").value("Pedro Proença"))
        .andExpect(jsonPath("$.certificado").value(true));
  }

  @Test
  void testGetAllArbitros() throws Exception {
    arbitroRepository.save(new Arbitro("Carlos Xistra", true));

    mockMvc
        .perform(get("/api/arbitros"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.[*].nome", hasItem("Carlos Xistra")));
  }

  @Test
  void testGetArbitroById() throws Exception {
    Arbitro arbitro = arbitroRepository.save(new Arbitro("Artur Soares Dias", true));

    mockMvc
        .perform(get("/api/arbitros/" + arbitro.getId()))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.nome").value("Artur Soares Dias"))
        .andExpect(jsonPath("$.certificado").value(true));
  }

  @Test
  @DirtiesContext
  void testPutArbitro() throws Exception {

    Long arbitroId = arbitroRepository.findAll().get(0).getId();

    ArbitroDto updateDto = new ArbitroDto();
    updateDto.setId(arbitroId);
    updateDto.setNome("Artur");
    updateDto.setCertificado(false);

    mockMvc
        .perform(
            put("/api/arbitros/" + arbitroId)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updateDto)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.certificado").value(false))
        .andExpect(jsonPath("$.nome").value("Artur"));
  }

  @Test
  @DirtiesContext
  void testDeleteArbitro() throws Exception {
    Arbitro arbitro = arbitroRepository.save(new Arbitro("Manuel Oliveira", true));

    mockMvc.perform(delete("/api/arbitros/" + arbitro.getId())).andExpect(status().isNoContent());

    assert arbitroRepository.findById(arbitro.getId()).isEmpty();
  }
}
