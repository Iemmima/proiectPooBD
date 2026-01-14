package com.example.demo;

import com.example.demo.Repository.IngredientRepository;
import com.example.demo.Repository.RetetaRepository;
import com.example.demo.Repository.SetIngredienteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class QueriesController {

    private final RetetaRepository retetaRepository;
    private final IngredientRepository ingredientRepository;
    private final SetIngredienteRepository setIngredienteRepository;

    public QueriesController(RetetaRepository retetaRepository,
                             IngredientRepository ingredientRepository,
                             SetIngredienteRepository setIngredienteRepository) {
        this.retetaRepository = retetaRepository;
        this.ingredientRepository = ingredientRepository;
        this.setIngredienteRepository = setIngredienteRepository;
    }

    @GetMapping("/q703a")
    public String q703a(Model model) {
        model.addAttribute("retete", retetaRepository.q703a());
        return "q703a";
    }

    @GetMapping("/q703b")
    public String q703bForm(Model model) {
        // ca să nu fie null în pagină
        model.addAttribute("litera", "e");
        return "q703b";
    }

    @GetMapping("/q703b/search")
    public String q703bSearch(@RequestParam String litera, Model model) {
        model.addAttribute("litera", litera);
        model.addAttribute("rows", ingredientRepository.ingredienteCuLitera(litera));
        return "q703b";
    }

    @GetMapping("/q704a")
    public String q704a(Model model) {
        model.addAttribute("rez", setIngredienteRepository.q704a());
        return "q704a";
    }

    @GetMapping("/q704b")
    public String q704b(Model model) {
        model.addAttribute("perechi", setIngredienteRepository.q704b());
        return "q704b";
    }
    @GetMapping("/q705a")
    public String q705a(Model model) {
        model.addAttribute("rows", setIngredienteRepository.q705a());
        return "q705a";
    }

    @GetMapping("/q705b")
    public String q705b(Model model) {
        model.addAttribute("rows", setIngredienteRepository.q705b());
        return "q705b";
    }


    @GetMapping("/q706a")
    public String q706a(Model model) {
        model.addAttribute("rows", setIngredienteRepository.q706a());
        return "q706a";
    }

    @GetMapping("/q706b")
    public String q706b(Model model) {
        model.addAttribute("avg", setIngredienteRepository.q706b());
        return "q706b";
    }

}
