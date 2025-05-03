package pt.ul.fc.css.soccernow.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.persistence.EntityNotFoundException;

import org.springframework.web.bind.annotation.RequestBody;
import pt.ul.fc.css.soccernow.dto.ArbitroDto;
import pt.ul.fc.css.soccernow.dto.JogadorDto;
import pt.ul.fc.css.soccernow.dto.UtilizadorDto;
import pt.ul.fc.css.soccernow.handlers.Utilizador_Handler;

@RestController
@RequestMapping("/api/utilizadores")
public class UtilizadorController {

    @Autowired
    private final Utilizador_Handler utilizadorHandler;

    public UtilizadorController(Utilizador_Handler utilizadorHandler) {
        this.utilizadorHandler = utilizadorHandler;
    }

    @GetMapping("/utilizadores")
    public ResponseEntity<List<UtilizadorDto>> getAllUsers(){
        List<UtilizadorDto> customers = utilizadorHandler.getAllUsers();

        return ResponseEntity.ok(customers);
    }

    @GetMapping("/jogadores")
    public ResponseEntity<List<JogadorDto>> getAllPlayers(){
        List<JogadorDto> customers = utilizadorHandler.getAllPlayers();

        return ResponseEntity.ok(customers);
    }

    @GetMapping("/arbitros")
    public ResponseEntity<List<ArbitroDto>> getAllRefs(){
        List<ArbitroDto> customers = utilizadorHandler.getAllRefs();

        return ResponseEntity.ok(customers);
    }

    @PutMapping("/utilizadores/{id}")
    public ResponseEntity<UtilizadorDto> updateUser(@PathVariable Long id,@RequestBody UtilizadorDto dto) {
        dto.setPkId(id);
        UtilizadorDto updatedDto = utilizadorHandler.updateUtilizador(dto);
        return updatedDto != null ?    ResponseEntity.ok(updatedDto) : 
                                        ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping("/utilizadores/{id}")
    public ResponseEntity<UtilizadorDto> deleteUser(@PathVariable Long id) {
        UtilizadorDto deletedUser = utilizadorHandler.removeUtilizador(id);

        return deletedUser != null ?    ResponseEntity.ok(deletedUser) : 
                                        ResponseEntity.status(HttpStatus.NOT_FOUND).build();

    }

    @DeleteMapping("/jogadores/{id}")
    public ResponseEntity<UtilizadorDto> deletePlayer(@PathVariable Long id) {
        UtilizadorDto deletedUser = utilizadorHandler.removeUtilizador(id);

        return deletedUser != null ?    ResponseEntity.ok(deletedUser) : 
                                        ResponseEntity.status(HttpStatus.NOT_FOUND).build();

    }

    @DeleteMapping("/arbitros/{id}")
    public ResponseEntity<ArbitroDto> deleteRef(@PathVariable Long id) {
        ArbitroDto deletedUser = utilizadorHandler.removeArbitro(id);

        return deletedUser != null ?    ResponseEntity.ok(deletedUser) : 
                                        ResponseEntity.status(HttpStatus.NOT_FOUND).build();

    }

    @PostMapping("/utilizador")
    public ResponseEntity<UtilizadorDto> registerUser(@RequestBody UtilizadorDto userDto) {
        UtilizadorDto registeredUser = utilizadorHandler.registarUtilizador(userDto);

        return registeredUser != null ? ResponseEntity.ok(registeredUser) : 
                                        ResponseEntity.badRequest().build();
    }

    @PostMapping("/jogador")
    public ResponseEntity<JogadorDto> registerJogador(@RequestBody JogadorDto jDto) {
        JogadorDto registeredUser = utilizadorHandler.registarJogador(jDto);

        return registeredUser != null ? ResponseEntity.ok(registeredUser) : 
                                        ResponseEntity.badRequest().build();
    }

    @PostMapping("/arbitro")
    public ResponseEntity<ArbitroDto> registerArbitro(@RequestBody ArbitroDto refDto) {
        ArbitroDto registeredUser = utilizadorHandler.registarArbitro(refDto);

        return registeredUser != null ? ResponseEntity.ok(registeredUser) : 
                                        ResponseEntity.badRequest().build();
    }

    @GetMapping("/utilizadores/{id}")
    public ResponseEntity<UtilizadorDto> getUser(@PathVariable Long id) {
        UtilizadorDto user = utilizadorHandler.searchUtilizador(id);

        return user != null ?   ResponseEntity.ok(user) : 
                                ResponseEntity.notFound().build();
    }

    @GetMapping("/jogadores/{id}")
    public ResponseEntity<JogadorDto> getPlayer(@PathVariable Long id) {
        JogadorDto user = utilizadorHandler.searchPlayer(id);

        return user != null ?   ResponseEntity.ok(user) : 
                                ResponseEntity.notFound().build();
    }

    @GetMapping("/arbitros/{id}")
    public ResponseEntity<ArbitroDto> getRef(@PathVariable Long id) {
        ArbitroDto user = utilizadorHandler.searchArbitro(id);

        return user != null ?   ResponseEntity.ok(user) : 
                                ResponseEntity.notFound().build();
    }
}
