package pt.ul.fc.css.soccernow.controllers;

import io.swagger.annotations.ApiOperation;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.ul.fc.css.soccernow.dto.CampeonatoPontosDto;
import pt.ul.fc.css.soccernow.dto.JogoDto;
import pt.ul.fc.css.soccernow.handlers.CampeonatoPontosHandler;

@RestController
@RequestMapping("/api/campeonatoPontos")
public class CampeonatoPontosController {

  @Autowired private final CampeonatoPontosHandler campeonatoPontosHandler;

  public CampeonatoPontosController(CampeonatoPontosHandler campeonatoPontosHandler) {
    this.campeonatoPontosHandler = campeonatoPontosHandler;
  }

  @GetMapping
  @ApiOperation(
      value = "Get all campeonatos",
      notes = "Retrieves a list with all campeonatos along with their associated estatisticas.")
  public ResponseEntity<List<CampeonatoPontosDto>> getAllCampeonatos() {
    List<CampeonatoPontosDto> campeonatos = campeonatoPontosHandler.getAll();
    return ResponseEntity.ok(campeonatos);
  }

  @GetMapping("/{id}")
  @ApiOperation(
      value = "Get campeonato by ID",
      notes =
          "Retrieves a specific campeonato and its estatisticas by its ID. Returns 404 if not"
              + " found.")
  public ResponseEntity<CampeonatoPontosDto> getCampeonatoById(@PathVariable Long id) {
    CampeonatoPontosDto campeonato = campeonatoPontosHandler.getById(id);
    return (campeonato != null) ? ResponseEntity.ok(campeonato) : ResponseEntity.notFound().build();
  }

  @PostMapping
  @ApiOperation(
      value = "Create a new campeonato",
      notes = "Creates a new campeonato with empty estatisticas and returns the created resource.")
  public ResponseEntity<CampeonatoPontosDto> createCampeonato(
      @RequestBody CampeonatoPontosDto dto) {
    CampeonatoPontosDto createdCampeonato = campeonatoPontosHandler.add(dto);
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
    CampeonatoPontosDto updatedCampeonato = campeonatoPontosHandler.update(id, dto);
    return (updatedCampeonato != null)
        ? ResponseEntity.ok(updatedCampeonato)
        : ResponseEntity.notFound().build();
  }

  @DeleteMapping("/{id}")
  @ApiOperation(
      value = "Delete a campeonato",
      notes = "Deletes a campeonato by ID. Returns 204 if deleted, or 404 if not found.")
  public ResponseEntity<Void> deleteCampeonato(@PathVariable Long id) {
    boolean removed = campeonatoPontosHandler.delete(id);
    return removed ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }

  @PostMapping("/{campeonatoId}/jogos")
  @ApiOperation(
      value = "Add a Jogo to a Campeonato",
      notes = "Adds a Jogo to a Campeonato via its Id")
  public ResponseEntity<CampeonatoPontosDto> addJogoToCampeonato(
      @PathVariable Long campeonatoId, @RequestBody JogoDto jogoDto) {

    CampeonatoPontosDto campeonatoPontos = campeonatoPontosHandler.addJogo(campeonatoId, jogoDto);
    return ResponseEntity.ok().body(campeonatoPontos);
  }

  @DeleteMapping("/{campeonatoId}/jogos/{jogoId}")
  @ApiOperation(
      value = "Deletes a Jogo of a Campeonato",
      notes = "Deletes a Jogo of a Campeonato via their Ids, only works if Jogo hasnt been started")
  public ResponseEntity<Void> removeJogoFromCampeonato(
      @PathVariable Long campeonatoId, @PathVariable Long jogoId) {

    boolean success = campeonatoPontosHandler.removeJogo(campeonatoId, jogoId);
    return success ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }

  @GetMapping("/{campeonatoId}/jogos")
  @ApiOperation(
      value = "Gets all Jogos of a Campeonato",
      notes = "Return all the Jogos of a Cameponto received via id")
  public ResponseEntity<List<JogoDto>> getJogosByCampeonato(@PathVariable Long campeonatoId) {
    List<JogoDto> jogos = campeonatoPontosHandler.getJogos(campeonatoId);
    return ResponseEntity.ok(jogos);
  }

  // Filters

  @GetMapping("/filtrar/nome")
  public ResponseEntity<List<CampeonatoPontosDto>> filtrarPorNome(@RequestParam String nome) {
    List<CampeonatoPontosDto> result = campeonatoPontosHandler.filtrarPorNome(nome);
    return result == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(result);
  }

  @GetMapping("/filtrar/equipa")
  public ResponseEntity<List<CampeonatoPontosDto>> filtrarPorEquipa(@RequestParam String equipa) {
    List<CampeonatoPontosDto> result = campeonatoPontosHandler.filtrarPorEquipa(equipa);
    return result == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(result);
  }

  @GetMapping("/filtrar/jogos-realizados")
  public ResponseEntity<List<CampeonatoPontosDto>> filtrarPorJogosRealizados(
      @RequestParam long num) {
    List<CampeonatoPontosDto> result = campeonatoPontosHandler.filtrarPorNumJogosRealizados(num);
    return result == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(result);
  }

  @GetMapping("/filtrar/jogos-por-realizar")
  public ResponseEntity<List<CampeonatoPontosDto>> filtrarPorJogosPorRealizar(
      @RequestParam long num) {
    List<CampeonatoPontosDto> result = campeonatoPontosHandler.filtrarPorNumJogosPorRealizar(num);
    return result == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(result);
  }
}
