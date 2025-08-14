package br.com.fiap.ufo.Controller;

import br.com.fiap.ufo.model.Shape;
import br.com.fiap.ufo.Service.UfosightingService;
import br.com.fiap.ufo.dto.UfoSightingForm;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/sightings")
public class UfoSightingController {

    private final UfosightingService service;

    public UfoSightingController(UfosightingService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("sightings", service.findAll());
        return "sightings/list";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("form", new UfoSightingForm());
        model.addAttribute("shapes", Shape.values());
        return "sightings/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("form") UfoSightingForm form,
                         BindingResult bindingResult,
                         Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("shapes", Shape.values());
            return "sightings/form";
        }
        service.save(form.toEntity());
        return "redirect:/sightings";
    }
}
