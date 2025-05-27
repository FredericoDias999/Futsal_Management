package pt.ul.fc.css.soccernow.controllers;

import io.swagger.annotations.ApiOperation;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.ul.fc.css.soccernow.dto.JogadorDto;
import pt.ul.fc.css.soccernow.handlers.JogadorHandler;

@RestController
@RequestMapping("/api/jogadores")
public class JogadorController {

  private final JogadorHandler jogadorHandler;

  public JogadorController(JogadorHandler jogadorHandler) {
    this.jogadorHandler = jogadorHandler;
  }

  @GetMapping
  @ApiOperation(value = "Get all jogadores", notes = "Returns a list of all jogadores.")
  public ResponseEntity<List<JogadorDto>> getAllJogadores() {
    return ResponseEntity.ok(jogadorHandler.getAll());
  }

  @GetMapping("/{id}")
  @ApiOperation(value = "Get jogador by ID", notes = "Returns a single jogador by its ID.")
  public ResponseEntity<JogadorDto> getJogadorById(@PathVariable Long id) {
    JogadorDto jogador = jogadorHandler.getById(id);
    if (jogador == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(jogador);
  }

  @PostMapping
  @ApiOperation(value = "Add Jogador", notes = "Add a new jogador and returns the jogador DTO.")
  public ResponseEntity<JogadorDto> createJogador(@RequestBody JogadorDto jogadorDto) {
    JogadorDto createdJogador = jogadorHandler.add(jogadorDto);
    URI location = URI.create("/api/jogadores/" + createdJogador.getId());
    return ResponseEntity.created(location).body(createdJogador);
  }

  @PutMapping("/{id}")
  @ApiOperation(value = "Update Jogador", notes = "Updates an existing jogo.")
  public ResponseEntity<JogadorDto> updateJogador(
      @PathVariable Long id, @RequestBody JogadorDto dto) {
    JogadorDto updatedJogador = jogadorHandler.update(id, dto);
    return (updatedJogador != null)
        ? ResponseEntity.ok(updatedJogador)
        : ResponseEntity.notFound().build();
  }

  @DeleteMapping("/{id}")
  @ApiOperation(value = "Delete Jogador", notes = "Deletes an existing jogo.")
  public ResponseEntity<Void> deleteJogador(@PathVariable Long id) {
    JogadorDto existing = jogadorHandler.getById(id);
    if (existing == null) {
      return ResponseEntity.notFound().build();
    }
    jogadorHandler.delete(id);
    return ResponseEntity.noContent().build();
  }

  // Filtros

  @GetMapping("/filtrar/nome")
  public ResponseEntity<List<JogadorDto>> filtrarPorNome(@RequestParam String nome) {
    List<JogadorDto> jogadores = jogadorHandler.filtrarPorNome(nome);

    if (jogadores == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(jogadores);
  }

  @GetMapping("/filtrar/posicao")
  public ResponseEntity<List<JogadorDto>> filtrarPorPosicao(@RequestParam boolean isGk) {
    List<JogadorDto> jogadores = jogadorHandler.filtrarPorPosicao(isGk);

    if (jogadores == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(jogadores);
  }

  @GetMapping("/filtrar/golos")
  public ResponseEntity<List<JogadorDto>> filtrarPorGolos(@RequestParam long numGolos) {
    List<JogadorDto> jogadores = jogadorHandler.filtrarPorNumGolos(numGolos);

    if (jogadores == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(jogadores);
  }

  @GetMapping("/filtrar/cartoes")
  public ResponseEntity<List<JogadorDto>> filtrarPorCartoes(@RequestParam long numCartoes) {
    List<JogadorDto> jogadores = jogadorHandler.filtrarPorNumCartoes(numCartoes);

    if (jogadores == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(jogadores);
  }

  @GetMapping("/filtrar/jogos")
  public ResponseEntity<List<JogadorDto>> filtrarPorJogos(@RequestParam long numJogos) {
    List<JogadorDto> jogadores = jogadorHandler.filtrarPorNumJogosRealizados(numJogos);

    if (jogadores == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(jogadores);
  }
}
