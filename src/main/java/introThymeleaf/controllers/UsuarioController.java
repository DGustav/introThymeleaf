package introThymeleaf.controllers;

import introThymeleaf.models.Usuario;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/usuarios")
public class UsuarioController {

    @GetMapping
    public String listarUsuarios(Model model) {
        List<Usuario> lista = Arrays.asList(
                new Usuario("Ana", "ana@example.com"),
                //
                new Usuario("Carlos", "carlos@example.com"),
                new Usuario("Sofía", "sofia@example.com")
        );

        model.addAttribute("usuarios", lista);
        return "index";
    }
}
