package pt.ul.fc.css.soccernow.controllers;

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

import pt.ul.fc.css.soccernow.dto.JogadorDto;
import pt.ul.fc.css.soccernow.dto.UtilizadorDto;
import pt.ul.fc.css.soccernow.handlers.JogadorHandler;


@Controller
@RequestMapping("/web")
public class WebUtilizadorController {

    Logger logger = LoggerFactory.getLogger(WebUtilizadorController.class);

    @Autowired
    private UtilizadorController utilizadorController;

    @Autowired
    private JogadorHandler jogadorHandler;

    public WebUtilizadorController() {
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
}
