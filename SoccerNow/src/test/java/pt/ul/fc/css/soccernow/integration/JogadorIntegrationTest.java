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
import pt.ul.fc.css.soccernow.repositories.JogadorRepository;

@SpringBootTest
@AutoConfigureMockMvc
public class JogadorIntegrationTest {
    @Autowired private MockMvc mockMvc;

    @Autowired private ObjectMapper objectMapper;

    @Autowired private JogadorRepository jogadorRepository;

    @Test
    void testPostJogador() throws Exception {
        Jogador jogador = new Jogador();
        jogador.setNome("Cristiano Ronaldo");
        jogador.setPosition(false);

        String jogadorJson = objectMapper.writeValueAsString(jogador);

        mockMvc
                .perform(
                        post("/api/utilizadores/jogadores").contentType(MediaType.APPLICATION_JSON).content(jogadorJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("Cristiano Ronaldo"))
                .andExpect(jsonPath("$.position").value(false));

        assert jogadorRepository.findAll().stream()
                .anyMatch(j -> j.getNome().equals("Cristiano Ronaldo"));
    }

    @Test
    void testGetAllJogadores() throws Exception {
        Jogador jogador = IntegrationTestUtils.createTestJogador("Kylian Mbappé");
        jogadorRepository.save(jogador);

        mockMvc
                .perform(get("/api/utilizadores/jogadores"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.[*].nome", hasItem("Kylian Mbappé")));
    }

    @Test
    void testGetJogadorById() throws Exception {
        Jogador jogador = IntegrationTestUtils.createTestJogador("Neymar Jr");
        jogadorRepository.save(jogador);

        mockMvc
                .perform(get("/api/utilizadores/jogadores/" + jogador.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Neymar Jr"))
                .andExpect(jsonPath("$.position").value(false));
    }

    @Test
    void testPutJogador() throws Exception {
        Jogador jogador = IntegrationTestUtils.createTestJogador("Bruno Fernandes");
        jogadorRepository.save(jogador);
        jogador.setPosition(true); // new value

        String updatedJson = objectMapper.writeValueAsString(jogador);

        mockMvc
                .perform(
                        put("/api/utilizadores/jogadores/" + jogador.getId())
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(updatedJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.position").value(true));
    }

    @Test
    void testDeleteJogador() throws Exception {
        Jogador jogador = IntegrationTestUtils.createTestJogador("João Félix");
        jogadorRepository.save(jogador);

        mockMvc.perform(delete("/api/utilizadores/jogadores/" + jogador.getId())).andExpect(status().isNoContent());

        assert jogadorRepository.findById(jogador.getId()).isEmpty();
    }
}
*/
