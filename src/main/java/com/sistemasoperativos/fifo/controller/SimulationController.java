package com.sistemasoperativos.fifo.controller;

import com.sistemasoperativos.fifo.model.SimulationForm;
import com.sistemasoperativos.fifo.model.SimulationResult;
import com.sistemasoperativos.fifo.service.FifoSimulationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class SimulationController {

    private final FifoSimulationService fifoSimulationService;

    public SimulationController(FifoSimulationService fifoSimulationService) {
        this.fifoSimulationService = fifoSimulationService;
    }

    @GetMapping("/")
    public String showHomePage(Model model) {
        model.addAttribute("simulationForm", new SimulationForm());
        model.addAttribute("result", null);
        model.addAttribute("error", null);
        return "index";
    }

    @PostMapping("/simulate")
    public String simulate(SimulationForm simulationForm, Model model) {
        try {
            fifoSimulationService.validate(simulationForm);
            SimulationResult result = fifoSimulationService.simulate(simulationForm);

            model.addAttribute("simulationForm", simulationForm);
            model.addAttribute("result", result);
            model.addAttribute("error", null);

        } catch (IllegalArgumentException exception) {
            model.addAttribute("simulationForm", simulationForm);
            model.addAttribute("result", null);
            model.addAttribute("error", exception.getMessage());
        }

        return "index";
    }

    @GetMapping("/example")
    public String loadExample(Model model) {
        SimulationForm example = new SimulationForm(
                3,
                "7 0 1 2 0 3 0 4 2 3 0 3 2"
        );

        model.addAttribute("simulationForm", example);
        model.addAttribute("result", null);
        model.addAttribute("error", null);

        return "index";
    }
}