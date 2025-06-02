package pt.ul.fc.css.soccernow.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/api")
    public String customersPage() {
        return "layout"; // This maps to "src/main/resources/templates/utilizadores.html"
    }
}
