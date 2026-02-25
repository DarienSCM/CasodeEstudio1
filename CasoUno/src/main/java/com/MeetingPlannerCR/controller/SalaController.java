
package com.MeetingPlannerCR.controller;

import com.MeetingPlannerCR.model.Sala;
import com.MeetingPlannerCR.service.SalaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/sala")
public class SalaController {

    @Autowired
    private SalaService salaService;

    @GetMapping("/listado")
    public String listar(Model model) {
        model.addAttribute("salas", salaService.listarTodas());
        model.addAttribute("sala", new Sala()); 
        
        return "/sala/listado"; 
    }

    @GetMapping("/nuevo")
    public String nuevaSala(Model model) {
        model.addAttribute("sala", new Sala()); 
        return "/sala/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Sala sala, RedirectAttributes flash) {
        
        if (sala.getNombre() == null || sala.getNombre().isEmpty() || sala.getCapacidad() <= 0) {
            flash.addFlashAttribute("error", "Datos inválidos. El nombre es obligatorio y la capacidad > 0."); 
            return "redirect:/sala/nuevo";
        }
        
        salaService.guardar(sala);
        flash.addFlashAttribute("exito", "¡Sala registrada con éxito!"); 
        return "redirect:/sala/listado";
    }
    
    
}
