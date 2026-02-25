
package com.MeetingPlannerCR.controller;


import com.MeetingPlannerCR.model.Reunion;
import com.MeetingPlannerCR.service.ReunionService;
import com.MeetingPlannerCR.service.SalaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/reunion")
public class ReunionController {

    @Autowired
    private ReunionService reunionService;

    @Autowired
    private SalaService salaService; 

    @GetMapping("/listado")
    public String listar(Model model) {
        model.addAttribute("reuniones", reunionService.listarTodas());
        model.addAttribute("reunion", new Reunion()); 
        model.addAttribute("listadoSalas", salaService.listarTodas()); 
        model.addAttribute("salaService", salaService); 
        return "/reunion/listado";
}

    @GetMapping("/nuevo")
    public String nuevaReunion(Model model) {
        model.addAttribute("reunion", new Reunion()); 
        model.addAttribute("listadoSalas", salaService.listarTodas());  
        return "/reunion/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Reunion reunion, RedirectAttributes flash) {
        reunionService.guardar(reunion); 
        flash.addFlashAttribute("exito", "Reunión programada exitosamente."); 
        return "redirect:/reunion/listado"; 
    }
}
