package pt.ul.fc.css.soccernow.controllers;

import java.time.LocalTime;
import java.util.Collections;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import pt.ul.fc.css.soccernow.dto.ArbitroDto;
import pt.ul.fc.css.soccernow.dto.CampeonatoPontosDto;
import pt.ul.fc.css.soccernow.dto.EquipaDto;
import pt.ul.fc.css.soccernow.dto.EstatisticasDto;
import pt.ul.fc.css.soccernow.dto.JogadorDto;
import pt.ul.fc.css.soccernow.dto.JogoDto;
import pt.ul.fc.css.soccernow.dto.UtilizadorDto;
import pt.ul.fc.css.soccernow.entities.Campo;
import pt.ul.fc.css.soccernow.entities.ResultadoJogo;
import pt.ul.fc.css.soccernow.entities.Turno;
import pt.ul.fc.css.soccernow.handlers.ArbitroHandler;
import pt.ul.fc.css.soccernow.handlers.CampeonatoPontosHandler;
import pt.ul.fc.css.soccernow.handlers.EquipaHandler;
import pt.ul.fc.css.soccernow.handlers.EstatisticasHandler;
import pt.ul.fc.css.soccernow.handlers.JogadorHandler;
import pt.ul.fc.css.soccernow.handlers.JogoHandler;


@Controller
@RequestMapping("/web")
public class WebController {

    Logger logger = LoggerFactory.getLogger(WebController.class);

    @Autowired
    private UtilizadorController utilizadorController;

    @Autowired
    private JogadorHandler jogadorHandler;

    @Autowired
    private ArbitroHandler arbitroHandler;

    @Autowired
    private EquipaHandler equipaHandler;

    @Autowired
    private JogoHandler jogoHandler;

    @Autowired
    private CampeonatoPontosHandler campeonatoPontosHandler;

    @Autowired
    private EstatisticasHandler estatisticasHandler;

    public WebController() {
        super();
    }

    @GetMapping("/")
    public String paginaCliente(Model model) {
        model.addAttribute("content", "fragments/customer :: content");
        return "layout";
    }

    @GetMapping("/utilizadores")
    public String index(final Model model) {
        ResponseEntity<List<UtilizadorDto>> user = utilizadorController.getAllUsers();
        model.addAttribute("utilizadores", user.getBody());
        return "customer_list";
    }

    @GetMapping("/utilizadores/{id}")
    public String getUser(final Model model, @PathVariable Long id) {
        ResponseEntity<UtilizadorDto> c = utilizadorController.getUser(id);
        if (c != null) {
            model.addAttribute("utilizador", c.getBody());
            return "customer_detail";
        } else {
            return "error/404";
        }
    }

    @GetMapping("/utilizadores/{id}/delete")
    public String deleteUser(@PathVariable Long id) {
        ResponseEntity<UtilizadorDto> deletedUser = utilizadorController.deleteUser(id);
        return deletedUser != null ? "redirect:/web/utilizadores" : "error/404";
    }

    @GetMapping("/utilizadores/createPlayer")
    public String showCreatePlayerForm(Model model) {
        model.addAttribute("jogador", new JogadorDto());
        return "customer_add";
    }

    @PostMapping("/utilizadores/createPlayer")
    public String createUser(@ModelAttribute("jogador") JogadorDto dto, Model model) {
        JogadorDto jDto = jogadorHandler.add(dto);
        if (jDto != null) {
            return "redirect:/web/utilizadores";
        } else {
            model.addAttribute("error", "Error creating player");
            model.addAttribute("jogador", dto);
            return "customer_add"; 
        }
    }

    @PostMapping("/jogos/{jogoId}/resultado")
    public String updateResultadoJogo(
            @PathVariable Long jogoId,
            @RequestParam("resultadoJogo") ResultadoJogo resultadoJogo,
            Model model) {

        EstatisticasDto estatisticas = estatisticasHandler.updateResult(jogoId, resultadoJogo);

        if (estatisticas != null) {
            model.addAttribute("estatisticas", estatisticas);
            model.addAttribute("success", "Resultado atualizado com sucesso!");
        } else {
            model.addAttribute("error", "Jogo não encontrado.");
        }

        return "resultsGameUpdate"; 
    }

    @GetMapping("/jogos")
    public String showRegisterGame() {
        return "registerGame"; 
    }

    @GetMapping("/utilizadores/filterPlayer")
    public String showFilterForm() {
        return "filters"; 
    }

    @GetMapping("/utilizadores/filterRef")
    public String showFilterFormRef() {
        return "filtersRef"; 
    }

    @GetMapping("/utilizadores/filterTeam")
    public String showFilterFormTeams() {
        return "filtersTeam"; 
    }

    @GetMapping("/utilizadores/filterGame")
    public String showFilterFormGames() {
        return "filtersGame"; 
    }

    @GetMapping("/utilizadores/filterCampeonato")
    public String showFilterFormCampeonatos() {
        return "filtersCamp"; 
    }

    @GetMapping("/utilizadores/filterRef/resultados")
    public String filtrarArbitros(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) Boolean certificate,
            @RequestParam(required = false) Long numCartoes,
            @RequestParam(required = false) Long numJogos,
            Model model
    ) {
        List<ArbitroDto> arbitros = null;

        if (nome != null && !nome.isEmpty()) {
            arbitros = arbitroHandler.filtrarPorNome(nome);
        } if (numCartoes != null) {
           arbitros = arbitroHandler.filtrarPorCartoes(numCartoes);
        } 
        if (numJogos != null) {
            arbitros = arbitroHandler.filtrarPorJogos(numJogos);
        }

        model.addAttribute("arbitros", arbitros);
        return "resultsRef"; 
    }

    @GetMapping("/utilizadores/filterPlayer/resultados")
    public String filtrarJogadores(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) Boolean isGk,
            @RequestParam(required = false) Long numGolos,
            @RequestParam(required = false) Long numCartoes,
            @RequestParam(required = false) Long numJogos,
            Model model
    ) {
        List<JogadorDto> jogadores = null;

        if (nome != null && !nome.isEmpty()) {
            jogadores = jogadorHandler.filtrarPorNome(nome);
        } if (isGk != null) {
            jogadores = jogadorHandler.filtrarPorPosicao(isGk);
        } if (numGolos != null) {
            jogadores = jogadorHandler.filtrarPorNumGolos(numGolos);
        } if (numCartoes != null) {
            jogadores = jogadorHandler.filtrarPorNumCartoes(numCartoes);
        } if (numJogos != null) {
            jogadores = jogadorHandler.filtrarPorNumJogosRealizados(numJogos);
        }

        model.addAttribute("jogadores", jogadores);
        return "results"; 
    }

    @GetMapping("/utilizadores/filterTeam/resultados")
    public String filtrarEquipas(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) Integer numJogadores,
            @RequestParam(required = false) Integer numConquistas,
            @RequestParam(required = false) Long numVitorias,
            @RequestParam(required = false) Long numEmpates,
            @RequestParam(required = false) Long numDerrotas,
            @RequestParam(required = false) Boolean isGk,
            Model model
    ) {
        List<EquipaDto> equipas = null;

        if (nome != null && !nome.isEmpty()) {
            equipas = equipaHandler.filterByName(nome);
        }
        if (numJogadores != null) {
            equipas = equipaHandler.filterByNumJogadores(numJogadores);
        }
        if (numConquistas != null) {
            equipas = equipaHandler.filterByNumeroConquistas(numConquistas);
        }
        if (numVitorias != null) {
            equipas = equipaHandler.filterByNumeroVitorias(numVitorias);
        }
        if (numEmpates != null) {
            equipas = equipaHandler.filterByNumeroEmpates(numEmpates);
        }
        if (numDerrotas != null) {
            equipas = equipaHandler.filterByNumeroDerrotas(numDerrotas);
        }
        if (isGk != null) {
            equipas = equipaHandler.filterByMissingPosition(isGk);
        }

        model.addAttribute("equipas", equipas);
        return "resultsTeam"; 
    }

    @GetMapping("/utilizadores/filterGame/resultados")
    public String filtrarJogos(
            @RequestParam(required = false) Boolean realizados,
            @RequestParam(required = false) Integer numGolos,
            @RequestParam(required = false) String campo,  // passed as string
            @RequestParam(required = false) Turno turno,
            Model model
    ) {
        List<JogoDto> jogos = null;

        if (realizados != null) {
            jogos = realizados ? jogoHandler.filtrarJogosRealizados() : jogoHandler.filtrarJogosPorRealizar();
        }
        if (numGolos != null) {
            jogos = jogoHandler.filtrarPorNumGolos(numGolos);
        }
        if (campo != null && !campo.isEmpty()) {
            try {
                Campo campoEnum = Campo.valueOf(campo.toUpperCase());
                jogos = jogoHandler.filtrarPorCampo(campoEnum);
            } catch (IllegalArgumentException e) {
                jogos = Collections.emptyList(); // fallback if invalid enum string
            }
        }
        if (turno != null) {
            jogos = jogoHandler.filtrarPorTurno(turno);
        }

        model.addAttribute("jogos", jogos);
        return "resultsGames";
    }

    @GetMapping("/utilizadores/filterCampeonato/resultados")
    public String filtrarCampeonatos(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) Integer jogosPorRealizar,
            @RequestParam(required = false) Integer jogosRealizados,
            @RequestParam(required = false) String equipaName,
            Model model
    ) {
        List<CampeonatoPontosDto> campeonatos = null;
        if (nome != null && !nome.isEmpty()) {
            campeonatos = campeonatoPontosHandler.filtrarPorNome(nome);
        } if (equipaName != null) {
            campeonatos = campeonatoPontosHandler.filtrarPorEquipa(equipaName);
        } if (jogosPorRealizar != null) {
            campeonatos = campeonatoPontosHandler.filtrarPorNumJogosPorRealizar(jogosPorRealizar);
        } if (jogosRealizados != null) {
            campeonatos = campeonatoPontosHandler.filtrarPorNumJogosRealizados(jogosRealizados);
        }
        model.addAttribute("campeonatos", campeonatos);
        return "resultsCamp"; 
    }
}
