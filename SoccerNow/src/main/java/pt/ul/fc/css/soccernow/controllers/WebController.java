package pt.ul.fc.css.soccernow.controllers;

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
@RequestMapping("/")
public class WebController {

    Logger logger = LoggerFactory.getLogger(WebController.class);

    @Autowired
    private UtilizadorController utilizadorController;

    @Autowired
    private EquipaController equipaController;

    @Autowired
    private CampeonatoPontosController campeonatoPontosController;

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

    @GetMapping
    public String paginaCliente(Model model) {
        return "autentication";
    }

    @GetMapping("/web/utilizadores")
    public String index(final Model model) {
        ResponseEntity<List<UtilizadorDto>> user = utilizadorController.getAllUsers();
        model.addAttribute("utilizadores", user.getBody());
        return "customer_list";
    }

    

    @GetMapping("/web/utilizadores/{id}")
    public String getUser(final Model model, @PathVariable Long id) {
        ResponseEntity<UtilizadorDto> c = utilizadorController.getUser(id);
        if (c != null) {
            model.addAttribute("utilizador", c.getBody());
            return "customer_detail";
        } else {
            return "error/404";
        }
    }

    @GetMapping("/web/equipas")
    public String equipas(final Model model) {
        ResponseEntity<List<EquipaDto>> user = equipaController.getAllEquipas();
        model.addAttribute("equipas", user.getBody());
        return "equipas_list";
    }

    @GetMapping("/web/equipas/{id}")
    public String getEquipa(final Model model, @PathVariable Long id) {
        ResponseEntity<EquipaDto> e = equipaController.procurarEquipaPorId(id);
        if (e != null) {
            model.addAttribute("equipa", e.getBody());
            return "equipa_detail";
        } else{
            return "error/404";
        }
    }

    @GetMapping("/web/campeonatos")
    public String campeonatos(final Model model) {
        ResponseEntity<List<CampeonatoPontosDto>> user = campeonatoPontosController.getAllCampeonatos();
        model.addAttribute("campeonatos", user.getBody());
        return "campeonatos_list";
    }

    @GetMapping("/web/campeonatos/{id}")
    public String getCampeonato(final Model model, @PathVariable Long id) {
        ResponseEntity<CampeonatoPontosDto> e = campeonatoPontosController.getCampeonatoById(id);
        if (e != null) {
            model.addAttribute("campeonato", e.getBody());
            return "campeonato_detail";
        } else{
            return "error/404";
        }
    }
    
    @GetMapping("/web/utilizadores/{id}/delete")
    public String deleteUser(@PathVariable Long id) {
        ResponseEntity<UtilizadorDto> deletedUser = utilizadorController.deleteUser(id);
        return deletedUser != null ? "redirect:/web/utilizadores" : "error/404";
    }

    @GetMapping("/web/utilizadores/createPlayer")
    public String showCreatePlayerForm(Model model) {
        model.addAttribute("jogador", new JogadorDto());
        return "customer_add";
    }

    @PostMapping("/web/utilizadores/createPlayer")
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

    @PostMapping("/web/jogos/{jogoId}/resultado")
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

    @GetMapping("/web/jogos")
    public String showRegisterGame() {
        return "registerGame"; 
    }

    @GetMapping("/web/utilizadores/filterPlayer")
    public String showFilterForm() {
        return "filters"; 
    }

    @GetMapping("/web/utilizadores/filterRef")
    public String showFilterFormRef() {
        return "filtersRef"; 
    }

    @GetMapping("/web/utilizadores/filterTeam")
    public String showFilterFormTeams() {
        return "filtersTeam"; 
    }

    @GetMapping("/web/utilizadores/filterGame")
    public String showFilterFormGames() {
        return "filtersGame"; 
    }

    @GetMapping("/web/utilizadores/filterCampeonato")
    public String showFilterFormCampeonatos() {
        return "filtersCamp"; 
    }

    @GetMapping("/web/utilizadores/filterRef/resultados")
    public String filtrarArbitros(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) Boolean certificate,
            @RequestParam(required = false) Long numCartoes,
            @RequestParam(required = false) Long numJogos,
            Model model
    ) {
        List<ArbitroDto> arbitros = arbitroHandler.getAll();

        if (nome != null && !nome.isEmpty()) {
            arbitros = arbitroHandler.filtrarPorNome(nome);
        } else if (numCartoes != null) {
           arbitros = arbitroHandler.filtrarPorCartoes(numCartoes);
        } 
        else if (numJogos != null) {
            arbitros = arbitroHandler.filtrarPorJogos(numJogos);
        }

        model.addAttribute("arbitros", arbitros);
        return "resultsRef"; 
    }

    @GetMapping("/web/utilizadores/filterPlayer/resultados")
    public String filtrarJogadores(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) Boolean isGk,
            @RequestParam(required = false) Long numGolos,
            @RequestParam(required = false) Long numCartoes,
            @RequestParam(required = false) Long numJogos,
            Model model
    ) {
        List<JogadorDto> jogadores = jogadorHandler.getAll();

        if (nome != null && !nome.isEmpty()) {
            jogadores = jogadorHandler.filtrarPorNome(nome);
        } else if (isGk != null) {
            jogadores = jogadorHandler.filtrarPorPosicao(isGk);
        } else if (numGolos != null) {
            jogadores = jogadorHandler.filtrarPorNumGolos(numGolos);
        } else if (numCartoes != null) {
            jogadores = jogadorHandler.filtrarPorNumCartoes(numCartoes);
        } else if (numJogos != null) {
            jogadores = jogadorHandler.filtrarPorNumJogosRealizados(numJogos);
        }

        model.addAttribute("jogadores", jogadores);
        return "results"; 
    }

    @GetMapping("/web/utilizadores/filterTeam/resultados")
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
        List<EquipaDto> equipas = equipaHandler.getAll();

        if (nome != null && !nome.isEmpty()) {
            equipas = equipaHandler.filterByName(nome);
        }
        else if (numJogadores != null) {
            equipas = equipaHandler.filterByNumJogadores(numJogadores);
        }
        else if (numConquistas != null) {
            equipas = equipaHandler.filterByNumeroConquistas(numConquistas);
        }
        else if (numVitorias != null) {
            equipas = equipaHandler.filterByNumeroVitorias(numVitorias);
        }
        else if (numEmpates != null) {
            equipas = equipaHandler.filterByNumeroEmpates(numEmpates);
        }
        else if (numDerrotas != null) {
            equipas = equipaHandler.filterByNumeroDerrotas(numDerrotas);
        }
        else if (isGk != null) {
            equipas = isGk
                ? equipaHandler.filterByMissingPosition()
                : equipaHandler.filterByGoalkeeper();
        }

        model.addAttribute("equipas", equipas);
        return "resultsTeam"; 
    }

    @GetMapping("/web/utilizadores/filterGame/resultados")
    public String filtrarJogos(
            @RequestParam(required = false) Boolean realizados,
            @RequestParam(required = false) Integer numGolos,
            @RequestParam(required = false) String campo,  // passed as string
            @RequestParam(required = false) Turno turno,
            Model model
    ) {
        List<JogoDto> jogos = jogoHandler.getAll();

        if (realizados != null) {
            jogos = realizados ? jogoHandler.filtrarJogosRealizados() : jogoHandler.filtrarJogosPorRealizar();
        }
        else if (numGolos != null) {
            jogos = jogoHandler.filtrarPorNumGolos(numGolos);
        }
        else if (campo != null && !campo.isEmpty()) {
            try {
                Campo campoEnum = Campo.valueOf(campo.toUpperCase());
                jogos = jogoHandler.filtrarPorCampo(campoEnum);
            } catch (IllegalArgumentException e) {
                jogos = Collections.emptyList(); // fallback if invalid enum string
            }
        }
        else if (turno != null) {
            jogos = jogoHandler.filtrarPorTurno(turno);
        }

        model.addAttribute("jogos", jogos);
        return "resultsGame";
    }

    @GetMapping("/web/utilizadores/filterCampeonato/resultados")
    public String filtrarCampeonatos(
            @RequestParam(required = false) String nome,
            @RequestParam(required = false) Integer jogosPorRealizar,
            @RequestParam(required = false) Integer jogosRealizados,
            @RequestParam(required = false) String equipaName,
            Model model
    ) {
        List<CampeonatoPontosDto> campeonatos = campeonatoPontosHandler.getAll();
        if (nome != null && !nome.isEmpty()) {
            campeonatos = campeonatoPontosHandler.filtrarPorNome(nome);
        } else if (equipaName != null && !equipaName.isBlank()) {
            campeonatos = campeonatoPontosHandler.filtrarPorEquipa(equipaName);
        } else if (jogosPorRealizar != null) {
            campeonatos = campeonatoPontosHandler.filtrarPorNumJogosPorRealizar(jogosPorRealizar);
        } else if (jogosRealizados != null) {
            campeonatos = campeonatoPontosHandler.filtrarPorNumJogosRealizados(jogosRealizados);
        }
        model.addAttribute("campeonatos", campeonatos);
        return "resultsCamp"; 
    }
}
