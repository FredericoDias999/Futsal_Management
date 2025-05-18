package pt.ul.fc.css.soccernow.controllers;

import io.swagger.annotations.ApiOperation;
import java.net.URI;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pt.ul.fc.css.soccernow.dto.EquipaDto;
import pt.ul.fc.css.soccernow.dto.JogadorDto;
import pt.ul.fc.css.soccernow.handlers.EquipaHandler;

@RestController
@RequestMapping("/api/equipas")
public class EquipaController {

  @Autowired private final EquipaHandler equipaHandler;

  public EquipaController(EquipaHandler equipaHandler) {
    this.equipaHandler = equipaHandler;
  }

  @PostMapping("/equipa")
  public ResponseEntity<EquipaDto> criarEquipa(@RequestBody EquipaDto equipaDto) {
    EquipaDto novaEquipa = equipaHandler.criarEquipa(equipaDto.getNome(), equipaDto.getJogadores());

    return novaEquipa != null
        ? ResponseEntity.created(URI.create("/api/equipas/equipa" + novaEquipa.getId()))
            .body(novaEquipa)
        : ResponseEntity.badRequest().build();
  }

  @PutMapping("/equipa/{id}")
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

  @GetMapping("/equipa/nome/{nome}")
  public ResponseEntity<EquipaDto> procurarEquipaPorNome(@PathVariable String nome) {
    EquipaDto equipa = equipaHandler.procurarEquipaNome(nome);

    return equipa != null ? ResponseEntity.ok(equipa) : ResponseEntity.badRequest().build();
  }

  @GetMapping("/equipa/{id}")
  public ResponseEntity<EquipaDto> procurarEquipaPorId(@PathVariable Long id) {
    boolean existe = equipaHandler.verificarEquipa(id);
    if (!existe) {
      return ResponseEntity.notFound().build();
    }

    EquipaDto equipa = equipaHandler.procurarEquipaId(id);

    return equipa != null ? ResponseEntity.ok(equipa) : ResponseEntity.badRequest().build();
  }

  // Endpoint para remover uma equipa
  @DeleteMapping("/equipa/{id}")
  public ResponseEntity<Void> removerEquipa(@PathVariable Long id) {
    boolean existe = equipaHandler.verificarEquipa(id);

    if (!existe) {
      return ResponseEntity.notFound().build();
    }
    equipaHandler.removerEquipa(id);
    return ResponseEntity.noContent().build();
  }
}
