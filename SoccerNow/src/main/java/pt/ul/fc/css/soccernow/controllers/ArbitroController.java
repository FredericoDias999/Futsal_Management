package pt.ul.fc.css.soccernow.controllers;

import io.swagger.annotations.ApiOperation;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.ul.fc.css.soccernow.dto.ArbitroDto;
import pt.ul.fc.css.soccernow.handlers.ArbitroHandler;

@RestController
@RequestMapping("/api/arbitros")
public class ArbitroController {

  @Autowired private final ArbitroHandler arbitroHandler;

  public ArbitroController(ArbitroHandler arbitroHandler) {
    this.arbitroHandler = arbitroHandler;
  }

  @GetMapping
  @ApiOperation(value = "Get all arbitros", notes = "Returns a list of all arbitros.")
  public ResponseEntity<List<ArbitroDto>> getAllArbitros() {
    return ResponseEntity.ok(arbitroHandler.getAll());
  }

  @GetMapping("/{id}")
  @ApiOperation(value = "Get arbitro by ID", notes = "Returns a single arbitro by its ID.")
  public ResponseEntity<ArbitroDto> getArbitroById(@PathVariable Long id) {
    ArbitroDto arbitro = arbitroHandler.getById(id);
    if (arbitro == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(arbitro);
  }

  @PostMapping
  @ApiOperation(value = "Add Arbitro", notes = "Add a new arbitro and returns the arbitro DTO.")
  public ResponseEntity<ArbitroDto> createArbitro(@RequestBody ArbitroDto arbitroDto) {
    ArbitroDto createdArbitro = arbitroHandler.add(arbitroDto);
    URI location = URI.create("/api/arbitros/" + createdArbitro.getId());
    return ResponseEntity.created(location).body(createdArbitro);
  }

  @PutMapping("/{id}")
  @ApiOperation(value = "Update Arbitro", notes = "Updates an existing arbitro.")
  public ResponseEntity<ArbitroDto> updateArbitro(
      @PathVariable Long id, @RequestBody ArbitroDto dto) {
    ArbitroDto updatedArbitro = arbitroHandler.update(id, dto);
    return (updatedArbitro != null)
        ? ResponseEntity.ok(updatedArbitro)
        : ResponseEntity.notFound().build();
  }

  @DeleteMapping("/{id}")
  @ApiOperation(value = "Delete Arbitro", notes = "Deletes an existing arbitro.")
  public ResponseEntity<Void> deleteArbitro(@PathVariable Long id) {
    ArbitroDto existing = arbitroHandler.getById(id);
    if (existing == null) {
      return ResponseEntity.notFound().build();
    }
    arbitroHandler.delete(id);
    return ResponseEntity.noContent().build();
  }

  // Filters

  @GetMapping("/filtrar/nome")
  public ResponseEntity<List<ArbitroDto>> filtrarPorNome(@RequestParam String nome) {
    List<ArbitroDto> arbitros = arbitroHandler.filtrarPorNome(nome);

    if (arbitros == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(arbitros);
  }

  @GetMapping("/filtrar/jogos")
  public ResponseEntity<List<ArbitroDto>> filtrarPorJogos(@RequestParam long numJogos) {
    List<ArbitroDto> arbitros = arbitroHandler.filtrarPorJogos(numJogos);

    if (arbitros == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(arbitros);
  }

  @GetMapping("/filtrar/cartoes")
  public ResponseEntity<List<ArbitroDto>> filtrarPorCartoes(@RequestParam long numCartoes) {
    List<ArbitroDto> arbitros = arbitroHandler.filtrarPorCartoes(numCartoes);

    if (arbitros == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(arbitros);
  }
}
