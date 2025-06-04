package pt.ul.fc.css.soccernow.integration;

import static org.hamcrest.Matchers.hasItem;
import static org.hamcrest.Matchers.hasSize;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;

import pt.ul.fc.css.soccernow.dto.ArbitroDto;
import pt.ul.fc.css.soccernow.repositories.ArbitroRepository;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class ArbitroIntegrationTest {

  @Autowired private MockMvc mockMvc;
  @Autowired private ObjectMapper objectMapper;
  @Autowired private ArbitroRepository arbitroRepository;

  @Test
  void testGetAllArbitros() throws Exception {

    mockMvc
        .perform(get("/api/arbitros"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$", hasSize(1)))
        .andExpect(jsonPath("$.[*].nome", hasItem("João Arbitro")));
  }

  @Test
  void testGetArbitroById() throws Exception {

    mockMvc
        .perform(get("/api/arbitros/1"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.nome").value("João Arbitro"))
        .andExpect(jsonPath("$.certificado").value(true))
        .andExpect(jsonPath("$.deleted").value(false));
  }

  @Test
  void testGetArbitroByIdNotFound() throws Exception {

    mockMvc.perform(get("/api/arbitros/2")).andExpect(status().isNotFound());
  }

  @Test
  @DirtiesContext
  void testPostArbitro() throws Exception {
    ArbitroDto arbitroDto = new ArbitroDto();
    arbitroDto.setNome("Pedro Proença");
    arbitroDto.setNif("123456789");
    arbitroDto.setCertificado(true);

    mockMvc
        .perform(
            post("/api/arbitros")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(arbitroDto)))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.nome").value("Pedro Proença"))
        .andExpect(jsonPath("$.certificado").value(true))
        .andExpect(jsonPath("$.deleted").value(false));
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
        .andExpect(jsonPath("$.nome").value("Artur"))
        .andExpect(jsonPath("$.deleted").value(false));
  }

  @Test
  @DirtiesContext
  void testDeleteArbitro() throws Exception {

    mockMvc.perform(get("/api/arbitros/1")).andExpect(status().isOk());

    mockMvc.perform(delete("/api/arbitros/1")).andExpect(status().isNoContent());

    mockMvc.perform(get("/api/arbitros/1")).andExpect(status().isNotFound());
  }
}
