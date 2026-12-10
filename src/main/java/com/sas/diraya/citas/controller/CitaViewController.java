package com.sas.diraya.citas.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.sas.diraya.citas.model.Cita;
import com.sas.diraya.citas.model.CitaService;
import com.sas.diraya.citas.model.EstadoCita;

import jakarta.validation.Valid;

@Controller
public class CitaViewController {

    private final CitaService citaService;

    public CitaViewController(CitaService citaService) {
        this.citaService = citaService;
    }

    @GetMapping("/")
    public String inicio() {
        return "redirect:/citas";
    }

    @GetMapping("/citas")
    public String listarCitas(Model model) {
        model.addAttribute("citas", citaService.getAllCitas());
        return "citas/lista";
    }

    @GetMapping("/citas/nueva")
    public String nuevaCita(Model model) {
        Cita cita = new Cita();
        cita.setEstado(EstadoCita.PENDIENTE);
        model.addAttribute("cita", cita);
        model.addAttribute("estados", EstadoCita.values());
        return "citas/formulario";
    }

    @GetMapping("/citas/editar/{id}")
    public String editarCita(@PathVariable("id") Long id, Model model,
                             RedirectAttributes redirectAttributes) {
        return citaService.getCita(id).map(cita -> {
            model.addAttribute("cita", cita);
            model.addAttribute("estados", EstadoCita.values());
            return "citas/formulario";
        }).orElseGet(() -> {
            redirectAttributes.addFlashAttribute("error", "No se ha encontrado la cita.");
            return "redirect:/citas";
        });
    }

    @PostMapping("/citas/guardar")
    public String guardarCita(@Valid @ModelAttribute("cita") Cita cita,
                              BindingResult resultado,
                              Model model,
                              RedirectAttributes redirectAttributes) {
        if (resultado.hasErrors()) {
            model.addAttribute("estados", EstadoCita.values());
            return "citas/formulario";
        }

        if (cita.getId() == null) {
            citaService.addCita(cita);
            redirectAttributes.addFlashAttribute("mensaje", "Cita creada correctamente.");
        } else if (citaService.updateCita(cita.getId(), cita).isPresent()) {
            redirectAttributes.addFlashAttribute("mensaje", "Cita modificada correctamente.");
        } else {
            redirectAttributes.addFlashAttribute("error", "No se ha encontrado la cita.");
        }

        return "redirect:/citas";
    }

    @PostMapping("/citas/eliminar/{id}")
    public String eliminarCita(@PathVariable("id") Long id,
                               RedirectAttributes redirectAttributes) {
        if (citaService.removeCitaID(id)) {
            redirectAttributes.addFlashAttribute("mensaje", "Cita eliminada correctamente.");
        } else {
            redirectAttributes.addFlashAttribute("error", "No se ha encontrado la cita.");
        }

        return "redirect:/citas";
    }
}
