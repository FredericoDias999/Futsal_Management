package pt.ul.fc.css.soccernow.controllers;

import io.swagger.annotations.ApiOperation;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.ul.fc.css.soccernow.dto.CampeonatoPontosDto;
import pt.ul.fc.css.soccernow.handlers.CampeonatoPontosHandler;

@RestController
@RequestMapping("/api/campeonatoPontos")
public class CampeonatoPontosController {

  @Autowired private CampeonatoPontosHandler campeonatoHandler;

  @GetMapping
  @ApiOperation(
      value = "Get all campeonatos",
      notes = "Retrieves a list with all campeonatos along with their associated estatisticas.")
  public ResponseEntity<List<CampeonatoPontosDto>> getAllCampeonatos() {
    List<CampeonatoPontosDto> campeonatos = campeonatoHandler.getAll();
    return ResponseEntity.ok(campeonatos);
  }

  @GetMapping("/{id}")
  @ApiOperation(
      value = "Get campeonato by ID",
      notes =
          "Retrieves a specific campeonato and its estatisticas by its ID. Returns 404 if not"
              + " found.")
  public ResponseEntity<CampeonatoPontosDto> getCampeonatoById(@PathVariable Long id) {
    CampeonatoPontosDto campeonato = campeonatoHandler.getById(id);
    return (campeonato != null) ? ResponseEntity.ok(campeonato) : ResponseEntity.notFound().build();
  }

  @PostMapping
  @ApiOperation(
      value = "Create a new campeonato",
      notes = "Creates a new campeonato with empty estatisticas and returns the created resource.")
  public ResponseEntity<CampeonatoPontosDto> createCampeonato(
      @RequestBody CampeonatoPontosDto dto) {
    CampeonatoPontosDto createdCampeonato = campeonatoHandler.add(dto);
    return ResponseEntity.created(URI.create("/api/campeonatoPontos/" + createdCampeonato.getId()))
        .body(createdCampeonato);
  }

  @PutMapping("/{id}")
  @ApiOperation(
      value = "Update a campeonato",
      notes =
          "Updates an existing campeonato and its estatisticas. Returns 404 if the match does not"
              + " exist.")
  public ResponseEntity<CampeonatoPontosDto> updateCampeonato(
      @PathVariable Long id, @RequestBody CampeonatoPontosDto dto) {
    CampeonatoPontosDto updatedCampeonato = campeonatoHandler.update(id, dto);
    return (updatedCampeonato != null)
        ? ResponseEntity.ok(updatedCampeonato)
        : ResponseEntity.notFound().build();
  }

  @DeleteMapping("/{id}")
  @ApiOperation(
      value = "Delete a campeonato",
      notes = "Deletes a campeonato by ID. Returns 204 if deleted, or 404 if not found.")
  public ResponseEntity<Void> deleteCampeonato(@PathVariable Long id) {
    boolean removed = campeonatoHandler.delete(id);
    return removed ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }
}
