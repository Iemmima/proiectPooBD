package com.example.demo;

import com.example.demo.Repository.CategorieRepository;
import com.example.demo.Repository.IngredientRepository;
import com.example.demo.Repository.RetetaRepository;
import com.example.demo.Repository.SetIngredienteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TablesController {

    private final CategorieRepository categorieRepository;
    private final IngredientRepository ingredientRepository;
    private final RetetaRepository retetaRepository;
    private final SetIngredienteRepository setIngredienteRepository;

    public TablesController(CategorieRepository categorieRepository,
                            IngredientRepository ingredientRepository,
                            RetetaRepository retetaRepository,
                            SetIngredienteRepository setIngredienteRepository) {
        this.categorieRepository = categorieRepository;
        this.ingredientRepository = ingredientRepository;
        this.retetaRepository = retetaRepository;
        this.setIngredienteRepository = setIngredienteRepository;
    }

    @GetMapping("/table/categorie")
    public String tableCategorie(Model model) {
        model.addAttribute("rows", categorieRepository.findAllRaw());
        return "table_categorie";
    }

    @GetMapping("/table/ingredient")
    public String tableIngredient(Model model) {
        model.addAttribute("rows", ingredientRepository.findAllRaw());
        return "table_ingredient";
    }

    @GetMapping("/table/reteta")
    public String tableReteta(Model model) {
        model.addAttribute("rows", retetaRepository.findAllRaw());
        return "table_reteta";
    }

    @GetMapping("/table/set_ingrediente")
    public String tableSetIngrediente(Model model) {
        model.addAttribute("rows", setIngredienteRepository.findAllRaw());
        return "table_set_ingrediente";
    }
}
