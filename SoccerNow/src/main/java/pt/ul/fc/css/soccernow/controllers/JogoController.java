package pt.ul.fc.css.soccernow.controllers;

import io.swagger.annotations.ApiOperation;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.ul.fc.css.soccernow.dto.CartaoDto;
import pt.ul.fc.css.soccernow.dto.EstatisticasDto;
import pt.ul.fc.css.soccernow.dto.GoloDto;
import pt.ul.fc.css.soccernow.dto.JogoDto;
import pt.ul.fc.css.soccernow.entities.Campo;
import pt.ul.fc.css.soccernow.entities.Estatisticas;
import pt.ul.fc.css.soccernow.entities.ResultadoJogo;
import pt.ul.fc.css.soccernow.entities.Turno;
import pt.ul.fc.css.soccernow.handlers.EstatisticasHandler;
import pt.ul.fc.css.soccernow.handlers.JogoHandler;

@RestController
@RequestMapping("/api/jogos")
public class JogoController {

  @Autowired private JogoHandler jogoHandler;

  @Autowired private EstatisticasHandler estatisticasHandler;

  @GetMapping
  @ApiOperation(
      value = "Get all jogos",
      notes = "Retrieves a list with all jogos along with their associated estatisticas.")
  public ResponseEntity<List<JogoDto>> getAllJogos() {
    List<JogoDto> jogos = jogoHandler.getAll();
    return ResponseEntity.ok(jogos);
  }

  @GetMapping("/{id}")
  @ApiOperation(
      value = "Get jogo by ID",
      notes = "Retrieves a specific jogo and its estatisticas by its ID. Returns 404 if not found.")
  public ResponseEntity<JogoDto> getJogoById(@PathVariable Long id) {
    JogoDto jogo = jogoHandler.getById(id);
    return (jogo != null) ? ResponseEntity.ok(jogo) : ResponseEntity.notFound().build();
  }

  @PostMapping
  @ApiOperation(
      value = "Create a new jogo",
      notes = "Creates a new jogo with empty estatisticas and returns the created resource.")
  public ResponseEntity<JogoDto> createJogo(@RequestBody JogoDto dto) {
    JogoDto createdJogo = jogoHandler.add(dto);
    return ResponseEntity.created(URI.create("/api/jogos/" + createdJogo.getId()))
        .body(createdJogo);
  }

  @PutMapping("/{id}")
  @ApiOperation(
      value = "Update a jogo",
      notes =
          "Updates an existing jogo and its estatisticas. Returns 404 if the match does not exist.")
  public ResponseEntity<JogoDto> updateJogo(@PathVariable Long id, @RequestBody JogoDto dto) {
    JogoDto updatedJogo = jogoHandler.update(id, dto);
    return (updatedJogo != null)
        ? ResponseEntity.ok(updatedJogo)
        : ResponseEntity.notFound().build();
  }

  @DeleteMapping("/{id}")
  @ApiOperation(
      value = "Delete a jogo",
      notes = "Deletes a jogo by ID. Returns 204 if deleted, or 404 if not found.")
  public ResponseEntity<Void> deleteJogo(@PathVariable Long id) {
    boolean removed = jogoHandler.delete(id);
    return removed ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
  }

  @PostMapping("/{jogoId}/resultado/{resultadoJogo}")
  @ApiOperation(
      value = "Update resultado de um jogo pelo ID",
      notes = "Updates the result of  a specific jogo.")
  public ResponseEntity<EstatisticasDto> updateJogoResult(
      @PathVariable Long jogoId, @PathVariable ResultadoJogo resultadoJogo) {
    EstatisticasDto estatisticas = estatisticasHandler.updateResult(jogoId, resultadoJogo);
    return (estatisticas != null)
        ? ResponseEntity.ok(estatisticas)
        : ResponseEntity.notFound().build();
  }

  @GetMapping("/{jogoId}/estatisticas")
  @ApiOperation(
      value = "Get estatisticas de um jogo pelo ID",
      notes = "Retrieves the estatisticas associated with a specific jogo.")
  public ResponseEntity<EstatisticasDto> getEstatisticasByJogoId(@PathVariable Long jogoId) {
    EstatisticasDto estatisticas = estatisticasHandler.getEstatisticasByJogoId(jogoId);
    return (estatisticas != null)
        ? ResponseEntity.ok(estatisticas)
        : ResponseEntity.notFound().build();
  }

  @PostMapping("/{jogoId}/golos")
  @ApiOperation(
      value = "Add golo to a jogo",
      notes = "Adds golo to the estatisticas of a specific jogo.")
  public ResponseEntity<EstatisticasDto> addGoloToJogo(
      @PathVariable Long jogoId, @RequestBody GoloDto goloDto) {
    Estatisticas estatisticas = estatisticasHandler.addGolo(jogoId, goloDto);
    return ResponseEntity.ok(estatisticasHandler.convertToDto(estatisticas));
  }

  @PostMapping("/{jogoId}/cartoes")
  @ApiOperation(
      value = "Add cartao to a jogo",
      notes = "Adds Cartao (amarelo or vermelho) to the estatisticas of a specific jogo.")
  public ResponseEntity<EstatisticasDto> addCartaoToJogo(
      @PathVariable Long jogoId, @RequestBody CartaoDto cartaoDto) {
    Estatisticas estatisticas = estatisticasHandler.addCartao(jogoId, cartaoDto);
    return ResponseEntity.ok(estatisticasHandler.convertToDto(estatisticas));
  }

  // Filter
  @GetMapping("/filtrar/realizados")
  public ResponseEntity<List<JogoDto>> filtrarJogosRealizados() {
    List<JogoDto> jogos = jogoHandler.filtrarJogosRealizados();
    return jogos == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(jogos);
  }

  @GetMapping("/filtrar/por-realizar")
  public ResponseEntity<List<JogoDto>> filtrarJogosPorRealizar() {
    List<JogoDto> jogos = jogoHandler.filtrarJogosPorRealizar();
    return jogos == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(jogos);
  }

  @GetMapping("/filtrar/golos")
  public ResponseEntity<List<JogoDto>> filtrarPorNumGolos(@RequestParam int numGolos) {
    List<JogoDto> jogos = jogoHandler.filtrarPorNumGolos(numGolos);
    return jogos == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(jogos);
  }

  @GetMapping("/filtrar/campo")
  public ResponseEntity<List<JogoDto>> filtrarPorCampo(@RequestParam Campo campo) {
    List<JogoDto> jogos = jogoHandler.filtrarPorCampo(campo);
    return jogos == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(jogos);
  }

  @GetMapping("/filtrar/turno")
  public ResponseEntity<List<JogoDto>> filtrarPorTurno(@RequestParam Turno turno) {
    List<JogoDto> jogos = jogoHandler.filtrarPorTurno(turno);
    return jogos == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(jogos);
  }
}
