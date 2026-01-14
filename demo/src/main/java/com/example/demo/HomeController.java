package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    /**
     * Pagina principala (meniul din templates/index.html)
     */
    @GetMapping("/")
    public String home() {
        return "redirect:/index";
    }
}
