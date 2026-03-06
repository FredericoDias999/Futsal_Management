package pt.ul.fc.css.soccernow.controllers;

import io.swagger.annotations.ApiOperation;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pt.ul.fc.css.soccernow.dto.EquipaDto;
import pt.ul.fc.css.soccernow.dto.JogadorDto;
import pt.ul.fc.css.soccernow.dto.TitularDto;
import pt.ul.fc.css.soccernow.handlers.EquipaHandler;

@RestController
@RequestMapping("/api/equipas")
public class EquipaController {

  @Autowired private final EquipaHandler equipaHandler;

  public EquipaController(EquipaHandler equipaHandler) {
    this.equipaHandler = equipaHandler;
  }

  @PostMapping()
  public ResponseEntity<EquipaDto> criarEquipa(@RequestBody EquipaDto equipaDto) {
    EquipaDto novaEquipa = equipaHandler.criarEquipa(equipaDto.getNome(), equipaDto.getJogadores());

    return novaEquipa != null
        ? ResponseEntity.created(URI.create("/api/equipas" + novaEquipa.getId())).body(novaEquipa)
        : ResponseEntity.badRequest().build();
  }

  @PutMapping("/{id}")
  public ResponseEntity<EquipaDto> atualizarEquipa(
      @PathVariable Long id, @RequestBody EquipaDto equipaDto) {
    List<JogadorDto> jogadores = equipaDto.getJogadores();
    String nome = equipaDto.getNome();
    EquipaDto equipaAtualizada = equipaHandler.atualizarEquipa(id, nome, jogadores);

    return equipaAtualizada != null
        ? ResponseEntity.ok(equipaAtualizada)
        : ResponseEntity.badRequest().build();
  }

  @GetMapping
  @ApiOperation(value = "Get all equipas", notes = "Returns a list of all equipas.")
  public ResponseEntity<List<EquipaDto>> getAllEquipas() {
    return ResponseEntity.ok(equipaHandler.getAll());
  }

  @GetMapping("/nome/{nome}")
  public ResponseEntity<EquipaDto> procurarEquipaPorNome(@PathVariable String nome) {
    EquipaDto equipa = equipaHandler.procurarEquipaNome(nome);

    return equipa != null ? ResponseEntity.ok(equipa) : ResponseEntity.badRequest().build();
  }

  @GetMapping("/{id}")
  public ResponseEntity<EquipaDto> procurarEquipaPorId(@PathVariable Long id) {
    boolean existe = equipaHandler.verificarEquipa(id);
    if (!existe) {
      return ResponseEntity.notFound().build();
    }

    EquipaDto equipa = equipaHandler.procurarEquipaId(id);

    return equipa != null ? ResponseEntity.ok(equipa) : ResponseEntity.badRequest().build();
  }

  // Endpoint para remover uma equipa
  @DeleteMapping("/{id}")
  public ResponseEntity<Void> removerEquipa(@PathVariable Long id) {
    boolean existe = equipaHandler.verificarEquipa(id);

    if (!existe) {
      return ResponseEntity.notFound().build();
    }
    equipaHandler.removerEquipa(id);
    return ResponseEntity.noContent().build();
  }

  @PostMapping("/{id}/jogadores")
  @ApiOperation(value = "Add new jogador", notes = "Adds a jogador and return the modified Equipa")
  public ResponseEntity<EquipaDto> adicionarJogadorEquipa(
      @PathVariable Long id, @RequestBody Long jogadorId) {

    EquipaDto equipaAtualizada = equipaHandler.adicionarJogador(id, jogadorId);

    return equipaAtualizada != null
        ? ResponseEntity.ok(equipaAtualizada)
        : ResponseEntity.notFound().build();
  }

  @DeleteMapping("/{id}/jogadores/{jogadorId}")
  @ApiOperation(
      value = "Remove jogadore from Equipa",
      notes = "Remove a jogador and return the modified Equipa")
  public ResponseEntity<EquipaDto> removerJogadorEquipa(
      @PathVariable Long id, @RequestBody Long jogadorId) {

    EquipaDto equipaAtualizada = equipaHandler.removerJogador(id, jogadorId);

    return equipaAtualizada != null
        ? ResponseEntity.ok(equipaAtualizada)
        : ResponseEntity.notFound().build();
  }

  /*  @PostMapping("/{id}/conquistas")
  @ApiOperation(value = "Add a conquista", notes = "Adds a conquista and return the modified Equipa")
  public ResponseEntity<EquipaDto> adicionarConquistaEquipa(
          @PathVariable Long id, @RequestBody ConquistaDto conquista) {

    EquipaDto equipaAtualizada = equipaHandler.adicionaConquista(id, jogadorIds);

    return equipaAtualizada != null
            ? ResponseEntity.ok(equipaAtualizada)
            : ResponseEntity.notFound().build();
  }*/

  @PutMapping("/{id}/titular")
  @ApiOperation(value = "Add new titular", notes = "Adds a titular and return the modified Equipa")
  public ResponseEntity<EquipaDto> adicionarJogadoresAEquipa(
      @PathVariable Long id, @RequestBody TitularDto titular) {

    System.out.println("== TITULAR DTO RECEIVED ==");
    System.out.println("Nome: " + titular.getNome());
    System.out.println("GK: " + (titular.getGk() != null ? titular.getGk().getId() : "null"));
    System.out.println("Jogadores:");
    if (titular.getJogadores() != null) {
      for (JogadorDto j : titular.getJogadores()) {
        System.out.println(" - " + j.getId() + " " + j.getNome());
      }
    }

    EquipaDto equipaAtualizada = equipaHandler.adicionarTitular(id, titular);

    return equipaAtualizada != null
        ? ResponseEntity.ok(equipaAtualizada)
        : ResponseEntity.notFound().build();
  }

  @ExceptionHandler(IllegalStateException.class)
  @ResponseStatus(HttpStatus.BAD_REQUEST)
  public ResponseEntity<String> handleIllegalStateException(IllegalStateException ex) {
    return ResponseEntity.badRequest().body(ex.getMessage());
  }
}
