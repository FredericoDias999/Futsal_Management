/*
package pt.ul.fc.css.soccernow.integration;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import pt.ul.fc.css.soccernow.dto.EquipaDto;
import pt.ul.fc.css.soccernow.repositories.EquipaRepository;

@SpringBootTest
@AutoConfigureMockMvc
public class EquipaIntegrationTest {

    @Autowired private MockMvc mockMvc;

    @Autowired private ObjectMapper objectMapper;

    @Autowired private EquipaRepository equipaRepository;

    private Long createdEquipaId;

    @BeforeEach
    public void setup() {
        equipaRepository.deleteAll();

        EquipaDto equipa = new EquipaDto();
        equipa.setNome("Benfica");

        try {
            String json = objectMapper.writeValueAsString(equipa);
            String response =
                    mockMvc
                            .perform(post("/api/equipas/equipa").contentType(MediaType.APPLICATION_JSON).content(json))
                            .andExpect(status().isCreated())
                            .andReturn()
                            .getResponse()
                            .getContentAsString();
            EquipaDto created = objectMapper.readValue(response, EquipaDto.class);
            createdEquipaId = created.getId();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void testGetAllEquipas() throws Exception {
        mockMvc
                .perform(get("/api/equipas/equipa"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].nome", is("Benfica")));
    }

    @Test
    public void testGetEquipaById() throws Exception {
        mockMvc
                .perform(get("/api/equipas/equipa/" + createdEquipaId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(createdEquipaId.intValue())))
                .andExpect(jsonPath("$.nome", is("Benfica")));
    }

    @Test
    public void testCreateEquipa() throws Exception {
        EquipaDto newEquipa = new EquipaDto();
        newEquipa.setNome("Porto");

        mockMvc
                .perform(
                        post("/api/equipas/equipa")a
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(newEquipa)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome", is("Porto")));
    }

    @Test
    public void testUpdateEquipa() throws Exception {
        EquipaDto updateDto = new EquipaDto();
        updateDto.setNome("Sporting");

        mockMvc
                .perform(
                        put("/api/equipas/equipa/" + createdEquipaId)
                                .contentType(MediaType.APPLICATION_JSON)
                                .content(objectMapper.writeValueAsString(updateDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(createdEquipaId.intValue())))
                .andExpect(jsonPath("$.nome", is("Sporting")));
    }

    @Test
    public void testDeleteEquipa() throws Exception {
        mockMvc.perform(delete("/api/equipas/equipa/" + createdEquipaId)).andExpect(status().isNoContent());

        mockMvc.perform(get("/api/equipas/equipa/" + createdEquipaId)).andExpect(status().isNotFound());
    }
}
*/
