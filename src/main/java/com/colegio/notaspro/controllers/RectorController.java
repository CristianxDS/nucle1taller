package com.colegio.notaspro.controllers;

import com.colegio.notaspro.models.Rector;
import com.colegio.notaspro.services.RectorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/rectors")
public class RectorController {
    private final RectorService service;

    public RectorController(RectorService service) { this.service = service; }

    @GetMapping
    public String list(Model model){
        model.addAttribute("rectors", service.list());
        return "rectors/list";
    }

    @GetMapping("/new")
    public String newForm(Model model){
        model.addAttribute("rector", new Rector());
        return "rectors/form";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable("id") Long id, Model model){
        model.addAttribute("rector", service.get(id));
        return "rectors/form";
    }

    @PostMapping("/save")
    public String save(@RequestParam(name="id", required=false) Long id,
                       @RequestParam(name="nombre") String nombre,
                       @RequestParam(name="email", required=false) String email){
        Rector r = (id != null) ? service.get(id) : new Rector();
        r.setNombre(nombre);
        r.setEmail(email);
        service.save(r);
        return "redirect:/rectors";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable("id") Long id){
        service.delete(id);
        return "redirect:/rectors";
    }
}
