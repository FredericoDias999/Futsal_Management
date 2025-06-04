package pt.ul.fc.css.soccernow.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.annotations.ApiOperation;
import pt.ul.fc.css.soccernow.dto.UtilizadorDto;
import pt.ul.fc.css.soccernow.handlers.UtilizadorHandler;

@RestController
@RequestMapping("/api/utilizadores")
public class UtilizadorController {

  @Autowired private final UtilizadorHandler utilizadorHandler;

  public UtilizadorController(UtilizadorHandler utilizadorHandler) {
    this.utilizadorHandler = utilizadorHandler;
  }

  @GetMapping()
  @ApiOperation(value = "Get all utilizadores", notes = "Returns a list of all utilizadores.")
  public ResponseEntity<List<UtilizadorDto>> getAllUsers() {
    List<UtilizadorDto> customers = utilizadorHandler.getAll();

    return ResponseEntity.ok(customers);
  }

  @GetMapping("/{id}")
  @ApiOperation(value = "Get utilizador by ID", notes = "Returns a single utilizador by its ID.")
  public ResponseEntity<UtilizadorDto> getUser(@PathVariable Long id) {
    UtilizadorDto user = utilizadorHandler.searchUtilizador(id);

    return user != null ? ResponseEntity.ok(user) : ResponseEntity.notFound().build();
  }

  @GetMapping("/nif/{nif}")
  @ApiOperation(value = "Get utilizador by NIF", notes = "Returns a single utilizador by its NIF.")
  public ResponseEntity<UtilizadorDto> getUser(@PathVariable String nif) {
    UtilizadorDto user = utilizadorHandler.searchUtilizadorNif(nif);

    return user != null ? ResponseEntity.ok(user) : ResponseEntity.notFound().build();
  }
  
  /*  @GetMapping("/{nome}")
  @ApiOperation(value = "Get utilizador by nome", notes = "Returns a single utilizador by its anme.")
  public ResponseEntity<UtilizadorDto> getUser(@PathVariable Long id) {
    UtilizadorDto user = utilizadorHandler.searchUtilizador(id);

    return user != null ? ResponseEntity.ok(user) : ResponseEntity.notFound().build();
  }*/

}
