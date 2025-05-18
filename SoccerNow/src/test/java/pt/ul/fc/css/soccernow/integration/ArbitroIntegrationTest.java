/*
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
import org.springframework.test.web.servlet.MockMvc;
import pt.ul.fc.css.soccernow.entities.*;
import pt.ul.fc.css.soccernow.repositories.ArbitroRepository;

@SpringBootTest
@AutoConfigureMockMvc
public class ArbitroIntegrationTest {
    @Autowired private MockMvc mockMvc;

    @Autowired private ObjectMapper objectMapper;

    @Autowired private ArbitroRepository arbitroRepository;

    @Test
    void testPostArbitro() throws Exception {
        Arbitro arbitro = new Arbitro();
        arbitro.setNome("Pedro Proença");
        arbitro.setCertificado(true);

        String arbitroJson = objectMapper.writeValueAsString(arbitro);

        mockMvc
                .perform(post("/api/utilizadores/arbitros").contentType(MediaType.APPLICATION_JSON).content(arbitroJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("Pedro Proença"))
                .andExpect(jsonPath("$.certificated").value(true));

        assert arbitroRepository.findAll().stream().anyMatch(a -> a.getNome().equals("Pedro Proença"));
    }

    @Test
    void testGetAllArbitros() throws Exception {
        Arbitro arbitro = IntegrationTestUtils.createTestArbitro("Carlos Xistra");
        arbitroRepository.save(arbitro);

        mockMvc
                .perform(get("/api/utilizadores/arbitros"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.[*].nome", hasItem("Carlos Xistra")));
    }

    @Test
    void testGetArbitroById() throws Exception {
        Arbitro arbitro = IntegrationTestUtils.createTestArbitro("Artur Soares Dias");
        arbitroRepository.save(arbitro);

        mockMvc
                .perform(get("/api/utilizadores/arbitros/" + arbitro.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Artur Soares Dias"))
                .andExpect(jsonPath("$.certificated").value(true));
    }

    @Test
    void testPutArbitro() throws Exception {
        Arbitro arbitro = IntegrationTestUtils.createTestArbitro("Jorge Sousa");
        arbitroRepository.save(arbitro);

        arbitro.setCertificado(false); // update

        String updatedJson = objectMapper.writeValueAsString(arbitro);

        mockMvc
                .perform(
                        put("/api/utilizadores/arbitros/" + arbitro.getId())
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(updatedJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.certificated").value(false));
    }

    @Test
    void testDeleteArbitro() throws Exception {
        Arbitro arbitro = IntegrationTestUtils.createTestArbitro("Manuel Oliveira");
        arbitroRepository.save(arbitro);

        mockMvc.perform(delete("/api/utilizadores/arbitros/" + arbitro.getId())).andExpect(status().isNoContent());

        assert arbitroRepository.findById(arbitro.getId()).isEmpty();
    }
}
*/
