package pt.ul.fc.css.soccernow.controllers;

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

import pt.ul.fc.css.soccernow.dto.UtilizadorDto;
import pt.ul.fc.css.soccernow.handlers.Utilizador_Handler;


@Controller
@RequestMapping("/api/utilizadores")
public class WebUtilizadorController {

    Logger logger = LoggerFactory.getLogger(WebUtilizadorController.class);

    @Autowired
    private UtilizadorController utilizadorController;

    @Autowired
    private Utilizador_Handler utilizadorHandler;

    public WebUtilizadorController(Utilizador_Handler utilizadorHandler) {
        super();
        this.utilizadorHandler = utilizadorHandler;
    }

    @GetMapping
    public String index(final Model model) {
        model.addAttribute("utilizadores", utilizadorController.getAllUsers());
        return "customer_list";
    }

    @GetMapping("/utilizadores/{id}")
    public String getUser(final Model model, @PathVariable Long id) {
        ResponseEntity<UtilizadorDto> c = utilizadorController.getUser(id);
        if (c != null) {
            model.addAttribute("customer", c);
            return "customer_detail";
        } else {
            return "error/404";
        }
    }

    @GetMapping("/{id}/delete")
    public String deleteUser(@PathVariable Long id) {
        UtilizadorDto deletedUser = utilizadorHandler.removeUtilizador(id);
        return deletedUser != null ? "redirect:/api/utilizadores" : "error/404";
    }


    @PostMapping("/utilizador")
    public String registerUserAction(final Model model, @ModelAttribute UtilizadorDto c) { 
            ResponseEntity<UtilizadorDto> user = utilizadorController.registerUser(c);
            if (user != null && user.getBody() != null) {
                UtilizadorDto c2 = user.getBody();
                logger.debug("Customer added to the database.");
                return "redirect:/api/utilizadores/" + c2.getPkId();
            }else{
                throw new IllegalArgumentException("Utilizador não existe.");
            }
    }
}
